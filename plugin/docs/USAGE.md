# Use CodexCommit

## Requirements

- Use PyCharm 2026.2.3, 2026.2.4 or 2026.3. The supported build range is `262.10968.92` through `263.*`. See the verification record for tested builds and acceptance limits.
- For version 1.1.19 and later, Linux x86-64 also supports native Codex CLI `0.180.0`. Other platforms block this CLI version.
- For version 1.1.14 and later, Linux also supports native Codex CLI `0.166.0`. Windows support for this CLI version remains blocked pending a native audit.
- For version 1.1.10 and later, install native Codex CLI `0.160.1` or `0.163.0`. Other CLI versions, including 0.174.0, are blocked pending a native policy audit. Settings shows the supported CLI versions.
- Versions through 1.1.8 require `0.160.1`.
- Use the CLI's default saved login for a personal, unmanaged account. Enterprise and managed account configurations are not supported.
- Configure an absolute path to native Git in the IDE. WSL and script wrappers are not supported.

These CLI and account requirements apply to source generation.
A selection containing only IDE workspace settings produces a fixed local draft without Codex or account calls.

The plugin detects the model saved in your normal Codex CLI home settings before each request.
Project-specific CLI settings and another process's `--profile` selection are excluded.
If no model is saved, it uses the CLI default. Use `/model` in Codex to change your selection.
The model must be available to your account and supported by the installed CLI.
No separate plugin model setting is necessary.
The plugin cannot detect an unsaved model selection in another running session.
The plugin does not include a CLI, a model, credentials, or an account.

The audited execution profile is for Windows and Linux. Linux generation with a real account remains untested.
This release blocks macOS execution. Its managed device policy controls have not been audited.
The plugin rejects known system or managed Codex configurations. This detection cannot prove that every account or computer is unmanaged.

Open Settings > Tools > CodexCommit to set the Codex executable path.
Click **Open setup guide** to open these requirements in your browser.
Click **Use PATH** to clear the field for automatic discovery.
Click **Apply** to save the setting. Click **Reset** to restore the saved path.
You can also leave the field empty. Use trusted native Codex and Git executables.

During generation, the plugin does not pass these settings to the CLI process:

- A custom `CODEX_HOME` directory. Model detection uses the CLI's normal saved settings.
- API keys from environment variables.
- Custom model providers.
- Proxy settings from environment variables.
- Remote execution settings.

Use a different integration if your account needs these settings.

## Prepare a commit message

1. Open the Commit tool window.
2. Select complete file changes in one changelist. Include all hunks. You can include eligible unversioned source files.
3. Examine the selected changes for private data and secrets.
4. Select Generate Commit Message with CodexCommit once.
5. Wait for the draft in the commit message field.
6. Examine or edit the draft. Make the commit yourself.

The button animates while generation runs. Power save and screen reader modes keep it static.
The animation stops when the request ends or the toolbar is hidden.

[View the button](images/generate-button.png) · [View a sample draft](images/commit-message.png)

The request runs in the background. No request or draft dialog opens.
The button sends the selected source patch and fixed instructions to OpenAI through your Codex CLI account.
The request includes filenames, code, and comments. It can include secrets that the automatic checks do not find.
Send only data that you have permission to disclose to OpenAI.
Cancel generation from the IDE background task control.
Cancellation after transmission cannot retract the request.

The prompt requests a subject of at most 50 characters and 1–3 bullet points.
Each bullet has at most 12 words. The complete message has at most 50 words.
These are model instructions. A model can return a different format. Edit the message if necessary.

The CLI sends each approved request to OpenAI through your Codex account.
A request can use account quota or incur charges. The service controls data processing and retention under your account terms.
This plugin does not provide an offline model. Cancellation cannot retract data that the service has received.

The plugin stops if it cannot represent the selected changes safely.
Selected eligible unversioned files enter the patch as additions. The plugin does not stage them.
It stops if a selected unversioned file is ignored, sensitive, unavailable, or now tracked. Refresh the Commit window or uncheck the file.
It excludes staged or custom revisions, partial file selections, other sensitive filenames, binary files, and symbolic links.
The files and their Git root must be inside the project directory.
Changes with no text difference are not supported.

The plugin preserves your message if you type during generation.
It also prevents draft application if the selection or included source content changes.
It does not stage files, make commits, push changes, or edit source files.
You decide when to make a commit.

## Limits

| Item | Limit |
| --- | --- |
| Selected tracked and unversioned files | 500 |
| Each file version | 50 MiB, within the combined limit |
| Combined before and after text | 50 MiB |
| Selected patch | 512 KiB |
| Complete request | 520 KiB |
| Draft message | 16 KiB and 100 lines |
| CLI generation time | 120 seconds |

The file size limit applies to each complete source file version, even when you change only one line.
Count both the Git baseline and the current file when you calculate the combined limit.
The limit applies to stored bytes and decoded UTF-8 text. Neither limit can exceed 50 MiB.
UTF-8 and BOM-marked UTF-16LE or UTF-16BE are supported. Malformed encodings and decoded NUL characters are rejected.
The patch uses normalized UTF-8 text. Encoding-only changes are not supported.
For example, a 20 MiB baseline and a 20 MiB current file use 40 MiB of that limit.
Only the patch and fixed instructions go into the request. The plugin does not truncate an oversized patch.
Select fewer changes if the patch exceeds its limit.
The model can impose a smaller context limit. A 50 MiB file allowance does not permit a 50 MiB request.
Content verification runs in the background. It remains subject to the combined limit.

Select individual unversioned source files. Directory selections are not supported.
The plugin does not add these files to Git.
You can keep tracked `.idea/workspace.xml` checked for your Git commit.
The same rule applies to nested `.idea/workspace.xml` files outside other sensitive directories.
The plugin does not read their old, current, or unsaved XML contents for generation.
It excludes those contents from hashes, size limits, and the request.
With source changes, the request includes only this fixed note about workspace settings:

> IDE workspace settings also changed. Their contents are excluded.

The note includes no workspace paths or values.
A workspace-only selection fills the commit message field with a fixed local draft. It makes no Codex or account calls.
Workspace autosaves do not discard a source draft. Selection, revision, path, symbolic link, and regular-file checks still apply.
Other IDE settings and credential files remain blocked. One blocked file stops the complete request.
The warning names that file and tells you to uncheck it in the Commit window.
The plugin does not change your checked files or commit their contents.
Check workspace settings for private data before you make your Git commit.

These limits reduce resource use and data exposure. They do not remove all risk.
Filename and content checks cannot find every secret or private record.
Examine the selected changes before you use the button.

The plugin uses a private temporary directory for CLI execution.
It requests a restricted, ephemeral CLI run. It removes temporary files after the run.
It does not store credentials or send data to a developer server. It has no developer telemetry service.
These controls cannot make an untrusted executable safe.
Read [PRIVACY.md](PRIVACY.md) and [security boundaries](../../.github/SECURITY.md) for the remaining limits.


## Install with Codex

1. Connect GitHub to Codex.
2. Select [CodexCommit](https://github.com/nvxraM/CodexCommit).
3. Ask: "Help me install CodexCommit in PyCharm from github.com/nvxraM/CodexCommit."
4. Complete the local PyCharm steps that Codex gives you.

Connecting the repository gives Codex access to the setup instructions.
It does not install the local plugin or sign in to your local Codex CLI.

## Manual install

After the update, check the Codex path in **Settings > Tools > CodexCommit**.
Version 1.1.2 introduced a new settings file. Set a custom executable path again if you update from an older version.

Download the plugin ZIP from the [latest GitHub release](https://github.com/nvxraM/CodexCommit/releases/latest).
Verify the ZIP with the `SHA256SUMS` file from that same release.
You can also build the ZIP from the source code.

1. Obtain the plugin ZIP.
2. Open Settings > Plugins.
3. Open the gear menu.
4. Select Install Plugin from Disk.
5. Select the ZIP.
6. Follow the IDE instructions.

The plugin retains the previous local plugin ID, `local.codex.commitmessage`.
It replaces that plugin instead of adding a second action.
The IDE decides whether a restart is necessary.

## Verification and release

Native plugin load and unload passed in an idle PyCharm instance.
Unload during an active job remains untested.
Plugin classloader garbage collection also remains untested.
Read [VERIFICATION.md](VERIFICATION.md) for the exact commands, results, and remaining acceptance tests.

Read [PUBLISHING.md](PUBLISHING.md) before a public release.
The source uses the [MIT license](../../LICENSE). Read the license before you distribute the plugin.
Automatic plugin publication is disabled.

The descriptions and this README use project rules based on ASD-STE100 Simplified Technical English.
No formal conformance assessment has been made. See [WRITING_GUIDE.md](WRITING_GUIDE.md) for the writing rules and project terms.

## Project directory refusals

CodexCommit uses the project directory reported by the IDE.
If a selected file is outside that directory, open its containing project with **File > Open**.
Then select the files again. A refresh does not change the IDE project directory.
A separate message identifies an invalid relative path during selection validation.
These notices omit absolute paths and file contents. IDE settings exclusions have a separate message.
A OneDrive path alone does not establish the cause of a refusal.
