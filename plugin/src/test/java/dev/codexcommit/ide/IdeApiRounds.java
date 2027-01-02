package dev.codexcommit.ide;
import com.intellij.openapi.application.*;
import com.intellij.openapi.editor.*;
import com.intellij.openapi.project.*;
import com.intellij.openapi.vcs.*;
import com.intellij.openapi.vcs.changes.*;
import com.intellij.openapi.vfs.LocalFileSystem;
import com.intellij.vcs.commit.*;
import com.intellij.vcsUtil.VcsUtil;
import git4idea.config.GitVcsApplicationSettings;
import java.lang.reflect.Proxy;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.BooleanSupplier;

public final class IdeApiRounds implements ApplicationStarter {
 static Path root, fixture, report; static Project project; static int passed,failed;
 interface Check {void run() throws Exception;}
 static void edt(Runnable r){if(ApplicationManager.getApplication().isDispatchThread())r.run();else ApplicationManager.getApplication().invokeAndWait(r);}
 static void require(boolean b,String m){if(!b)throw new AssertionError(m);}
 static void record(String s)throws Exception{Files.writeString(report,s+"\n",StandardOpenOption.CREATE,StandardOpenOption.APPEND);System.out.println(s);}
 static void test(String name,Check c)throws Exception{try{com.intellij.openapi.progress.ProgressManager.getInstance().runProcess(()->{try{c.run();}catch(Exception e){throw new RuntimeException(e);}},new com.intellij.openapi.progress.EmptyProgressIndicator());passed++;record("PASS "+name);}catch(Throwable e){failed++;record("FAIL "+name+": "+e);e.printStackTrace();}}
 static String git(String...args)throws Exception{List<String> cmd=new ArrayList<>(List.of(System.getProperty("codexcommit.qa.git"),"--no-optional-locks","-c","core.hooksPath="+(System.getProperty("os.name").startsWith("Windows")?"NUL":"/dev/null"),"-c","commit.gpgsign=false"));cmd.addAll(List.of(args));var b=new ProcessBuilder(cmd).directory(fixture.toFile()).redirectErrorStream(true);b.environment().put("GIT_CONFIG_GLOBAL",System.getProperty("os.name").startsWith("Windows")?"NUL":"/dev/null");b.environment().put("GIT_CONFIG_NOSYSTEM","1");var p=b.start();String text=new String(p.getInputStream().readAllBytes(),StandardCharsets.UTF_8);if(p.waitFor()!=0)throw new Exception("Synthetic Git command failed");return text.strip();}
 static FilePath file(String n){return VcsUtil.getFilePath(fixture.resolve(n).toFile(),false);}
 static final class Selection {
  List<Change> changes=new ArrayList<>();List<FilePath> unversioned=new ArrayList<>();Document message;CommitWorkflowUi ui;
  Selection(){edt(()->message=EditorFactory.getInstance().createDocument("User message"));CommitMessageUi commit=new CommitMessageUi(){public String getText(){return message.getText();}public void setText(String s){WriteAction.run(()->message.setText(s));}public void focus(){}public void startLoading(){}public void stopLoading(){}};ui=(CommitWorkflowUi)Proxy.newProxyInstance(getClass().getClassLoader(),new Class[]{CommitWorkflowUi.class},(p,m,a)->switch(m.getName()){case "getIncludedChanges","getDisplayedChanges"->List.copyOf(changes);case "getIncludedUnversionedFiles","getDisplayedUnversionedFiles"->List.copyOf(unversioned);case "getCommitMessageUi"->commit;case "activate"->true;default->null;});}
  ChangeSnapshot capture()throws Exception{ChangeSnapshot[] s={null};Exception[] e={null};edt(()->{try{s[0]=ChangeSnapshot.capture(project,ui,message);}catch(Exception x){e[0]=x;}});if(e[0]!=null)throw e[0];return s[0];}
 }
 static ContentRevision revision(String name,String hash){return new ContentRevision(){public FilePath getFile(){return file(name);}public String getContent(){throw new AssertionError("Baseline must come from native Git");}public com.intellij.openapi.vcs.history.VcsRevisionNumber getRevisionNumber(){return new com.intellij.openapi.vcs.history.VcsRevisionNumber(){public String asString(){return hash;}public int compareTo(com.intellij.openapi.vcs.history.VcsRevisionNumber other){return hash.compareTo(other.asString());}};}};}
 static Selection selection(){var s=new Selection();s.unversioned.add(file("source.py"));return s;}
 static void refuse(Check c)throws Exception{try{c.run();throw new AssertionError("Unsafe selection accepted");}catch(java.io.IOException|dev.codexcommit.core.ContentPolicy.ValidationException expected){}}
 static void backend(CodexCommitProjectService.Backend backend)throws Exception{Path exe=root.resolve("mock-native/"+(System.getProperty("os.name").startsWith("Windows")?"codex.exe":"codex"));Files.createDirectories(exe.getParent());Files.write(exe,System.getProperty("os.name").startsWith("Windows")?new byte[]{'M','Z',0,0}:new byte[]{0x7f,'E','L','F'});exe.toFile().setExecutable(true,true);CodexCommitSettings.getInstance().setExecutable(exe.toString());var service=project.getService(CodexCommitProjectService.class);require(!service.isBusy(),"Previous job busy");var f=CodexCommitProjectService.class.getDeclaredField("backend");f.setAccessible(true);f.set(service,backend);}
 static void start(Selection s){edt(()->project.getService(CodexCommitProjectService.class).start(s.ui,s.message));require(!project.getService(CodexCommitProjectService.class).isBusy(),"Headless task did not complete");}
 @Override public boolean isHeadless(){return true;}@Override public int getRequiredModality(){return NOT_IN_EDT;}
 @Override public void main(List<String> args){try{
  int round=Integer.getInteger("codexcommit.qa.round",1);root=Path.of(System.getProperty("codexcommit.qa.root")).toRealPath();for(String key:List.of("idea.config.path","idea.system.path","idea.plugins.path","idea.log.path","user.home")){require(Path.of(System.getProperty(key)).toAbsolutePath().normalize().startsWith(root),"QA requires isolated directories under its root");}require(Path.of(System.getProperty("codexcommit.qa.git")).isAbsolute(),"QA requires an absolute native Git path");report=root.resolve("result-round-"+round+".txt");Files.writeString(report,"");fixture=Files.createDirectory(root.resolve("round-"+round+"-"+System.currentTimeMillis()));git("init","--quiet","--template=");Files.writeString(fixture.resolve("baseline.py"),"print('baseline')\n");git("add",".");git("-c","user.name=Synthetic QA","-c","user.email=qa@example.invalid","commit","--quiet","-m","Create synthetic baseline");Files.writeString(fixture.resolve("source.py"),"print('selected')\n");project=com.intellij.openapi.project.ex.ProjectManagerEx.getInstanceEx().openProject(fixture,com.intellij.ide.impl.OpenProjectTask.build());edt(()->{GitVcsApplicationSettings.getInstance().setPathToGit(System.getProperty("codexcommit.qa.git"));LocalFileSystem.getInstance().refreshAndFindFileByNioFile(fixture);ProjectLevelVcsManager.getInstance(project).setDirectoryMappings(List.of(new VcsDirectoryMapping(fixture.toString(),"Git")));});
  boolean mapped=false;for(int attempt=0;attempt<100;attempt++){boolean[] ready={false};edt(()->{var vcs=ProjectLevelVcsManager.getInstance(project).getVcsRootObjectFor(file("source.py"));ready[0]=vcs!=null&&vcs.getVcs()!=null&&"Git".equals(vcs.getVcs().getName());});if(ready[0]){mapped=true;break;}Thread.sleep(100);}require(mapped,"QA setup: synthetic Git mapping did not become ready");
  record("ROUND "+round+" actual PyCharm API; synthetic backend; no native GUI input");
  test("valid executable Apply normalizes Unicode paths and survives UI recreation",()->{
   boolean windows=System.getProperty("os.name").startsWith("Windows");
   Path nativeFile=root.resolve("native path-\u03bb").resolve(windows?"codex.exe":"codex");
   Files.createDirectories(nativeFile.getParent());
   // Copy a real native launcher, but never execute it. This checks Settings, not Codex policy.
   Files.copy(Path.of(System.getProperty("java.home"),"bin",windows?"java.exe":"java"),nativeFile);
   require(nativeFile.toFile().setExecutable(true,true)||Files.isExecutable(nativeFile),"QA native fixture is not executable");
   edt(()->{
    String saved=CodexCommitSettings.getInstance().getExecutable();
    var settings=new CodexCommitConfigurable();
    try{
     CodexCommitSettings.getInstance().setExecutable("");
     var panel=(javax.swing.JPanel)settings.createComponent();
     var row=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
     var picker=(com.intellij.openapi.ui.TextFieldWithBrowseButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.CENTER);
     picker.setText(" \t"+nativeFile+"\t ");
     require(settings.isModified(),"Valid pending path was not detected");
     try{settings.apply();}catch(com.intellij.openapi.options.ConfigurationException e){throw new AssertionError("Valid native path refused",e);}
     require(CodexCommitSettings.getInstance().getExecutable().equals(nativeFile.toString()),"Apply did not normalize the saved path");
     require(!settings.isModified(),"Applied path is still modified");
     settings.reset();require(picker.getText().equals(nativeFile.toString()),"Reset did not show the normalized path");
     settings.disposeUIResources();
     panel=(javax.swing.JPanel)settings.createComponent();
     row=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
     picker=(com.intellij.openapi.ui.TextFieldWithBrowseButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.CENTER);
     require(picker.getText().equals(nativeFile.toString())&&!settings.isModified(),"Recreated UI lost the saved path");
    }finally{settings.disposeUIResources();CodexCommitSettings.getInstance().setExecutable(saved);}
   });
  });
  test("invalid executable Apply preserves saved settings and Reset restores the field",()->{
   Path wrapper=root.resolve("unsupported-wrapper.sh");
   Files.writeString(wrapper,"#!/bin/sh\nexit 0\n");wrapper.toFile().setExecutable(true,true);
   edt(()->{
    String saved=CodexCommitSettings.getInstance().getExecutable();
    var settings=new CodexCommitConfigurable();
    try{
     String stored=root.resolve("saved-native/codex").toString();
     CodexCommitSettings.getInstance().setExecutable(stored);
     var panel=(javax.swing.JPanel)settings.createComponent();
     var row=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
     var picker=(com.intellij.openapi.ui.TextFieldWithBrowseButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.CENTER);
     for(String invalid:List.of("relative/codex",root.resolve("missing-native/codex").toString(),wrapper.toString())){
      picker.setText(invalid);require(settings.isModified(),"Invalid pending path was not detected");
      boolean rejected=false;
      try{settings.apply();}catch(com.intellij.openapi.options.ConfigurationException expected){
       rejected=true;require(expected.getMessage()!=null&&!expected.getMessage().isBlank(),"Missing validation message");
      }
      require(rejected,"Invalid executable setting accepted");
      require(CodexCommitSettings.getInstance().getExecutable().equals(stored),"Failed Apply replaced saved setting");
      require(picker.getText().equals(invalid)&&settings.isModified(),"Failed Apply discarded pending input");
      settings.reset();require(picker.getText().equals(stored)&&!settings.isModified(),"Reset did not restore saved setting");
     }
    }finally{settings.disposeUIResources();CodexCommitSettings.getInstance().setExecutable(saved);}
   });
  });
  test("setup guide link preserves settings across repeated UI lifecycles",()->{edt(()->{
   String saved=CodexCommitSettings.getInstance().getExecutable();
   var settings=new CodexCommitConfigurable();
   for(int i=0;i<3;i++)try{
    var panel=(javax.swing.JPanel)settings.createComponent();
    var help=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.SOUTH);
    var link=(com.intellij.ui.components.BrowserLink)help.getComponent(0);
    require(link.getText().equals("Open setup guide")&&link.isEnabled(),"Setup guide action missing");
    require(link.getUrl().equals("https://github.com/nvxraM/CodexCommit/blob/main/plugin/docs/USAGE.md#requirements"),"Unexpected setup guide destination");
    require(link.getAccessibleContext().getAccessibleName().equals("Open setup guide"),"Setup guide accessible name missing");
    require(!settings.isModified()&&CodexCommitSettings.getInstance().getExecutable().equals(saved),"Help changed saved settings");
   }finally{settings.disposeUIResources();}
  });});
  test("regression selected addition and unchanged index",()->{String tree=git("write-tree");require(selection().capture().build(()->false).contains("source.py"),"Missing selected path");require(tree.equals(git("write-tree")),"Index altered");});
  test("regression selection freshness",()->{var s=selection();var snapshot=s.capture();snapshot.build(()->false);edt(()->{require(snapshot.isFresh(),"Initial selection stale");s.unversioned.clear();require(!snapshot.isFresh(),"Removed selection retained");});});
  test("regression binary refusal",()->{Files.write(fixture.resolve("binary.txt"),new byte[]{1,0,2});var s=new Selection();s.unversioned.add(file("binary.txt"));refuse(()->s.capture().build(()->false));});
  test("regression empty gitkeep",()->{
   Path placeholder=Files.writeString(fixture.resolve(".gitkeep"),"");
   // An external write can precede the VFS event. Select the file as the Commit window sees it.
   var virtual=LocalFileSystem.getInstance().refreshAndFindFileByNioFile(placeholder);
   require(virtual!=null,"QA setup: missing .gitkeep in VFS");
   var s=new Selection();s.unversioned.add(VcsUtil.getFilePath(virtual));
   require(s.capture().build(()->false).contains(".gitkeep"),"Empty addition omitted");
  });

  // Equal text can hide intervening edits. Check both freshness gates and a clean retry.
  for(boolean duringDiscovery:List.of(true,false)){
   test("edit and restore during "+(duringDiscovery?"model discovery":"generation"),()->{
    var s=selection();
    var resolves=new java.util.concurrent.atomic.AtomicInteger();
    var requests=new java.util.concurrent.atomic.AtomicInteger();
    var edited=new java.util.concurrent.atomic.AtomicBoolean();
    backend(new CodexCommitProjectService.Backend(){
     private void editAndRestore(){
      edt(()->{
       String original=s.message.getText();
       long stamp=s.message.getModificationStamp();
       WriteAction.run(()->s.message.setText("Temporary edit"));
       WriteAction.run(()->s.message.setText(original));
       edited.set(stamp!=s.message.getModificationStamp()&&original.equals(s.message.getText()));
      });
     }
     public String resolveModel(Path executable,BooleanSupplier cancelled){
      if(resolves.incrementAndGet()==1&&duringDiscovery)editAndRestore();
      return "gpt-test";
     }
     public String generate(Path executable,String prompt,String model,BooleanSupplier cancelled){
      requests.incrementAndGet();
      if(resolves.get()==1){
       if(!duringDiscovery)editAndRestore();
       return "Stale draft";
      }
      return "Fresh draft";
     }
    });
    start(s);
    int expected=duringDiscovery?0:1;
    require(edited.get(),"Fixture did not restore the text at a new document revision");
    require(resolves.get()==1&&requests.get()==expected,"Unexpected request count after edit");
    require(s.message.getText().equals("User message"),"Stale draft replaced restored message");
    start(s);
    require(resolves.get()==2&&requests.get()==expected+1,"Retry did not issue exactly one request");
    require(s.message.getText().equals("Fresh draft"),"Fresh retry did not apply");
   });
  }
  if(round==0){
   test("settings show audited CLI versions",()->{edt(()->{var settings=new CodexCommitConfigurable();try{var panel=(javax.swing.JPanel)settings.createComponent();boolean found=false;for(var component:panel.getComponents())if(component instanceof javax.swing.JLabel label && label.getText().contains(dev.codexcommit.core.CodexRunner.SUPPORTED_CLI_VERSIONS))found=true;require(found,"Settings omit supported CLI versions");require(!settings.isModified(),"Opening settings changed configuration");}finally{settings.disposeUIResources();}});});
   test("executable picker preserves validation reset and discovery",()->{edt(()->{
    var settings=new CodexCommitConfigurable();String saved=CodexCommitSettings.getInstance().getExecutable();
    try{CodexCommitSettings.getInstance().setExecutable("");var panel=(javax.swing.JPanel)settings.createComponent();
     var row=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
     var picker=(com.intellij.openapi.ui.TextFieldWithBrowseButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.CENTER);
     var label=(javax.swing.JLabel)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.WEST);
     require(picker.isEnabled(),"Picker disabled");require(label.getLabelFor()==picker.getTextField(),"Label target missing");
     require(!settings.isModified(),"Empty discovery path modified on open");
     picker.setText(root.resolve("missing-codex").toString());require(settings.isModified(),"Edited path not detected");
     try{settings.apply();throw new AssertionError("Missing executable accepted");}catch(com.intellij.openapi.options.ConfigurationException expected){}
     require(CodexCommitSettings.getInstance().getExecutable().isEmpty(),"Invalid path stored");
     settings.reset();require(picker.getText().isEmpty()&&!settings.isModified(),"Reset failed");
     picker.setText("  ");settings.apply();require(CodexCommitSettings.getInstance().getExecutable().isEmpty(),"Discovery path changed");
    }catch(com.intellij.openapi.options.ConfigurationException e){throw new RuntimeException(e);}finally{settings.disposeUIResources();CodexCommitSettings.getInstance().setExecutable(saved);}
   });});
   test("Use PATH clears only the pending setting until Apply",()->{edt(()->{
    var settings=new CodexCommitConfigurable();String saved=CodexCommitSettings.getInstance().getExecutable();
    try{CodexCommitSettings.getInstance().setExecutable(root.resolve("saved-native/codex").toString());
     var panel=(javax.swing.JPanel)settings.createComponent();
     var row=(javax.swing.JPanel)((java.awt.BorderLayout)panel.getLayout()).getLayoutComponent(java.awt.BorderLayout.NORTH);
     var picker=(com.intellij.openapi.ui.TextFieldWithBrowseButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.CENTER);
     var button=(javax.swing.JButton)((java.awt.BorderLayout)row.getLayout()).getLayoutComponent(java.awt.BorderLayout.EAST);
     String stored=CodexCommitSettings.getInstance().getExecutable();require(!settings.isModified(),"Initial setting modified");
     require(button.getText().equals("Use PATH"),"Discovery action missing");button.doClick();
     require(picker.getText().isEmpty()&&settings.isModified(),"Discovery action did not clear pending path");
     require(CodexCommitSettings.getInstance().getExecutable().equals(stored),"Discovery action saved before Apply");
     settings.reset();require(picker.getText().equals(stored)&&!settings.isModified(),"Reset did not restore stored path");
     button.doClick();settings.apply();require(CodexCommitSettings.getInstance().getExecutable().isEmpty()&&!settings.isModified(),"Apply did not enable discovery");
     button.doClick();require(!settings.isModified(),"Discovery action not idempotent");
    }catch(com.intellij.openapi.options.ConfigurationException e){throw new RuntimeException(e);}finally{settings.disposeUIResources();CodexCommitSettings.getInstance().setExecutable(saved);}
   });});

   test("tracked modified added deleted and renamed selection",()->{
    Files.writeString(fixture.resolve("delete.py"),"print('delete')\n");Files.writeString(fixture.resolve("old name.py"),"print('rename')\n");git("add","--","delete.py","old name.py");git("-c","user.name=Synthetic QA","-c","user.email=qa@example.invalid","commit","--quiet","-m","Add synthetic files");String rev=git("rev-parse","HEAD");
    Files.writeString(fixture.resolve("baseline.py"),"print('modified')\n");Files.delete(fixture.resolve("delete.py"));Files.move(fixture.resolve("old name.py"),fixture.resolve("new name.py"));Files.writeString(fixture.resolve("added.py"),"print('added')\n");edt(()->LocalFileSystem.getInstance().refreshAndFindFileByNioFile(fixture));
    var s=new Selection();s.changes.add(new Change(revision("baseline.py",rev),CurrentContentRevision.create(file("baseline.py"))));s.changes.add(new Change(null,CurrentContentRevision.create(file("added.py"))));s.changes.add(new Change(revision("delete.py",rev),null));s.changes.add(new Change(revision("old name.py",rev),CurrentContentRevision.create(file("new name.py"))));String tree=git("write-tree");String patch=s.capture().build(()->false);for(String name:List.of("baseline.py","added.py","delete.py","old name.py","new name.py"))require(patch.contains(name),"Missing change "+name);require(tree.equals(git("write-tree")),"Index changed");
   });
   test("mixed tracked and unversioned selection",()->{var s=selection();s.changes.add(new Change(revision("baseline.py",git("rev-parse","HEAD")),CurrentContentRevision.create(file("baseline.py"))));String patch=s.capture().build(()->false);require(patch.contains("baseline.py")&&patch.contains("source.py"),"Mixed selection omitted");});
   test("empty selection refused",()->refuse(()->new Selection().capture()));
   test("typed message preserves pending result",()->{var s=selection();backend(new CodexCommitProjectService.Backend(){public String resolveModel(Path e,BooleanSupplier c){return "gpt-test";}public String generate(Path e,String p,String m,BooleanSupplier c){edt(()->WriteAction.run(()->s.message.setText("New typed message")));return "Generated draft";}});start(s);require(s.message.getText().equals("New typed message"),"Typed message replaced");});
   for(String response:List.of("Valid draft","","bad\u0001message","x".repeat(17000)))test("response validation length "+response.length(),()->{backend(new CodexCommitProjectService.Backend(){public String resolveModel(Path e,BooleanSupplier c){return "gpt-test";}public String generate(Path e,String p,String m,BooleanSupplier c){return response;}});var s=selection();start(s);require(s.message.getText().equals(response.equals("Valid draft")?response:"User message"),"Unexpected draft application");});
   test("disposable local commit and push",()->{Path remote=root.resolve("remote.git");git("init","--bare","--quiet",remote.toString());git("add","--","source.py");git("-c","user.name=Synthetic QA","-c","user.email=qa@example.invalid","commit","--quiet","-m","Commit selected synthetic file");git("push",remote.toString(),"HEAD:refs/heads/qa");require(git("ls-remote",remote.toString(),"refs/heads/qa").startsWith(git("rev-parse","HEAD")),"Remote mismatch");require(git("ls-files","--others","--exclude-standard").contains("added.py"),"Unselected file staged");});
  }
  if(round==1)for(String name:List.of("space name.py","unicode-\u03bb.py","bom8.py","bom16le.py","bom16be.py"))test("encoding and path "+name,()->{String body="print('encoding')\n";byte[] bytes=name.equals("bom16le.py")?("\ufeff"+body).getBytes(StandardCharsets.UTF_16LE):name.equals("bom16be.py")?("\ufeff"+body).getBytes(StandardCharsets.UTF_16BE):((name.equals("bom8.py")?"\ufeff":"")+body).getBytes(StandardCharsets.UTF_8);Files.write(fixture.resolve(name),bytes);var s=new Selection();s.unversioned.add(file(name));String patch=s.capture().build(()->false);require(patch.contains("encoding")&&!patch.contains("\ufeff"),"Encoding mismatch");});
  if(round==2){
   test("outside project refused",()->{var s=new Selection();s.unversioned.add(VcsUtil.getFilePath(root.resolve("outside.py").toFile(),false));refuse(()->s.capture().build(()->false));});
   test("missing file refused",()->{var s=new Selection();s.unversioned.add(file("missing.py"));refuse(()->s.capture().build(()->false));});
   test("unversioned workspace refused",()->{Files.createDirectories(fixture.resolve(".idea"));Files.writeString(fixture.resolve(".idea/workspace.xml"),"<synthetic/>");var s=new Selection();s.unversioned.add(file(".idea/workspace.xml"));refuse(()->s.capture().build(()->false));});
   test("repository private exclude respected",()->{Files.createDirectories(fixture.resolve(".git/info"));Files.writeString(fixture.resolve(".git/info/exclude"),"private.py\n");Files.writeString(fixture.resolve("private.py"),"print('excluded')\n");var s=new Selection();s.unversioned.add(file("private.py"));refuse(()->s.capture().build(()->false));});
   test("duplicate refused",()->{var s=selection();s.unversioned.add(file("source.py"));refuse(()->s.capture().build(()->false));});
  }
  if(round==3)for(int i=0;i<5;i++){final int kind=i;test("provider fault "+kind,()->{var calls=new java.util.concurrent.atomic.AtomicInteger();backend(new CodexCommitProjectService.Backend(){public String resolveModel(Path e,BooleanSupplier c)throws Exception{if(kind==0)throw new java.io.IOException("Synthetic discovery failure");if(kind==1)throw new InterruptedException("Synthetic discovery cancellation");return "gpt-test";}public String generate(Path e,String p,String m,BooleanSupplier c)throws Exception{calls.incrementAndGet();if(kind==2)throw new InterruptedException("Synthetic cancellation");if(kind==3)throw new java.util.concurrent.TimeoutException("Synthetic timeout");throw new java.io.IOException("Synthetic protocol failure");}});var s=selection();start(s);require(s.message.getText().equals("User message"),"Message replaced");require(calls.get()==(kind<2?0:1),"Unexpected request count");});}
  if(round==4)for(int i=0;i<5;i++)test("model discovery reentrancy and stale selection "+i,()->{var resolves=new java.util.concurrent.atomic.AtomicInteger();var generations=new java.util.concurrent.atomic.AtomicInteger();var s=selection();var service=project.getService(CodexCommitProjectService.class);backend(new CodexCommitProjectService.Backend(){public String resolveModel(Path e,BooleanSupplier c){resolves.incrementAndGet();edt(()->{service.start(s.ui,s.message);s.unversioned.clear();});return "gpt-test";}public String generate(Path e,String p,String m,BooleanSupplier c){generations.incrementAndGet();return "Must not apply";}});start(s);require(resolves.get()==1&&generations.get()==0,"Stale request generated");require(s.message.getText().equals("User message"),"Message replaced");});
  if(round==2){
   test("symbolic link and directory escape refused",()->{Path outside=root.resolve("outside-source.py");Files.writeString(outside,"print('outside')\n");Path link=fixture.resolve("linked.py");Files.createSymbolicLink(link,outside);var s=new Selection();s.unversioned.add(file("linked.py"));refuse(()->s.capture().build(()->false));});
   test("sensitive source refused",()->{Files.writeString(fixture.resolve(".env"),"SYNTHETIC_ONLY=value\n");var s=new Selection();s.unversioned.add(file(".env"));refuse(()->s.capture().build(()->false));});
   test("large source refused",()->{Path large=fixture.resolve("large.py");try(var channel=java.nio.channels.FileChannel.open(large,StandardOpenOption.CREATE,StandardOpenOption.WRITE)){channel.position(50L*1024*1024);channel.write(java.nio.ByteBuffer.wrap(new byte[]{1}));}var s=new Selection();s.unversioned.add(file("large.py"));refuse(()->s.capture().build(()->false));});
  }
  if(round==4)test("in-flight service disposal cancels and preserves message",()->{var s=selection();var service=project.getService(CodexCommitProjectService.class);var signalled=new java.util.concurrent.atomic.AtomicBoolean();backend(new CodexCommitProjectService.Backend(){public String resolveModel(Path e,BooleanSupplier c){return "gpt-test";}public String generate(Path e,String p,String m,BooleanSupplier c){service.dispose();signalled.set(c.getAsBoolean());return "Must not apply";}});start(s);require(signalled.get(),"Disposal did not cancel backend");require(s.message.getText().equals("User message"),"Disposed result applied");});
  if(round==2){
   test("pending unversioned file becomes tracked",()->{
    String name="pending-tracked.py";Files.writeString(fixture.resolve(name),"print('pending tracked')\n");
    var s=new Selection();s.unversioned.add(file(name));var snapshot=s.capture();snapshot.build(()->false);
    require(snapshot.contentIsFresh(()->false),"Initial unversioned file stale");
    git("add","--",name);String stagedTree=git("write-tree");
    try{require(!snapshot.contentIsFresh(()->false),"Tracked file retained as unversioned");
     require(stagedTree.equals(git("write-tree")),"Freshness check changed the user index");
    }finally{git("reset","--quiet","HEAD","--",name);}
   });
   test("pending unversioned file becomes ignored",()->{
    String name="pending-ignored.py";Files.writeString(fixture.resolve(name),"print('pending ignored')\n");
    var s=new Selection();s.unversioned.add(file(name));var snapshot=s.capture();snapshot.build(()->false);
    require(snapshot.contentIsFresh(()->false),"Initial unversioned file stale");
    Path exclude=fixture.resolve(".git/info/exclude");Files.createDirectories(exclude.getParent());
    String original=Files.exists(exclude)?Files.readString(exclude):"";String tree=git("write-tree");
    try{Files.writeString(exclude,original+"\n"+name+"\n");
     require(!snapshot.contentIsFresh(()->false),"Ignored file retained as eligible");
     require(tree.equals(git("write-tree")),"Freshness check changed the user index");
    }finally{Files.writeString(exclude,original);}
   });
  }
  if(round==5)for(int i=0;i<10;i++){final int n=i;test("repeated disk freshness "+i,()->{String name="stability-"+n+".py";Files.writeString(fixture.resolve(name),"print('first')\n");var s=new Selection();s.unversioned.add(file(name));var snapshot=s.capture();snapshot.build(()->false);require(snapshot.contentIsFresh(()->false),"Fresh rejected");Files.writeString(fixture.resolve(name),"print('second')\n");require(!snapshot.contentIsFresh(()->false),"Stale accepted");});}
  edt(()->com.intellij.openapi.project.ex.ProjectManagerEx.getInstanceEx().forceCloseProject(project,true));record("TOTAL "+passed+" passed, "+failed+" failed");Thread.sleep(1500);System.exit(failed==0?0:2);
 }catch(Throwable e){e.printStackTrace();System.exit(3);}}
}
