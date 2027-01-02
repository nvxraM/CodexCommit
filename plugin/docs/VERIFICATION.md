# Verification record

## 1.1.19 - Linux x86-64 CLI audit - 2 January 2027

The [stable PyCharm feed](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
listed 2026.3.2 (PY-263.9005.85). The declared range remains 262.10968.92
through 263.*. The [stable Codex release](https://github.com/openai/codex/releases/tag/rust-v0.180.0)
was 0.180.0. The previous release blocked this version. The new check accepts
the exact version on Linux x86-64 hosts only. It uses the JVM operating system
and architecture properties. It does not attest the installed binary.

### Native CLI

The Linux x86-64 musl archive for 0.180.0 matched the official SHA-256
`5e71d014a798f154f0bf569f7b3b580b6506ddc3981fadbe8c7947c9bb8ea008`.
A separate source copy first tested the candidate. Review of the tagged
ModelInfo schema, tool registration, memory configuration and local exec
options showed no need to change the restricted command. The profile disables
web search and memory features. The new no-read option alone would not disable
memory generation.

The offline audit now checks the parsed top-level tools and model fields. It
places synthetic memories in both memory directories. All four accepted Linux
CLI versions (0.160.1, 0.163.0, 0.166.0 and 0.180.0) passed with gpt-5.4 and
gpt-5.5 as synthetic model IDs (8/8). Each native process used fake authentication
and an HTTP stub. Network traces showed only loopback IP connections. The
large selected prompt arrived intact. The tools array was empty. The audit
found no unrelated context markers in the body, no memory marker in headers,
and no prompt or draft markers in the temporary workspace after execution.
This does not test live authentication, remote defaults, model behavior,
unobserved storage locations or other operating systems and architectures.

### PyCharm workflows

The current-SDK Gradle build passed 187/187 groups before the fixture change.
The repository's local helper also passed 35 core and 50 IDE boundary groups.
One helper-built API baseline passed 20/21. PyCharm rejected a newly created
empty `.gitkeep` as non-text. A Gradle-built baseline passed 21/21 before
the test change. The failure was intermittent. The test now refreshes the
external write in the IDE virtual file system and selects the resulting file.
No production file check changed. The exact cause of the earlier failure
was not established.

The following runs used the current Gradle build with the revised test starter
in disposable copies. Each used a separate PyCharm profile, synthetic Git
project, IDE document, proxy selection and deterministic backend. The baseline
used a local bare remote for the commit and push. The counts are scenario
groups, not user sessions.

| Pass | Focus | Passed / total |
| --- | --- | ---: |
| Baseline | Settings, tracked and mixed selection, messages and local push | 21/21 |
| 1 | Spaces, Unicode and BOM-marked UTF-8 and UTF-16 | 14/14 |
| 2 | Boundaries, sensitive paths, size, symlinks and Git status changes | 19/19 |
| 3 | Provider failures, simulated timeout and cancellation | 14/14 |
| 4 | Repeated starts, stale selection and in-flight disposal | 15/15 |
| 5 | Ten repeated disk freshness checks and shared regressions | 19/19 |

Five additional rounds passed 81/81 groups. One extra round 4 launch timed
out during Git mapping before any test ran. A fresh profile completed it.
The separate supplemental harness passed 12/12 groups, including missing
Git, missing Codex and simulated model unavailability. The standard suite
checks partial hunks, malformed responses, process timeout, cancellation
and descendant cleanup.

The native Xvfb launch stopped at the PyCharm User Agreement. No terms were
accepted. Native click concurrency, the production Commit toolbar, dynamic
unload, live provider responses and native Windows and macOS remain untested.
The API tests use the project service. The native CLI tests exercise discovery
and the generation command separately from the IDE.

### Build notes

All three Linux PyCharm archives matched their published SHA-256 values.
The first temporary extraction ran out of space. The incomplete SDK build
and an offline attempt without cached compiler tasks are excluded. The
minimum SDK needed a fresh download after cache cleanup. A verifier invocation
with an unresolved path did not run any checks. Plugin Verifier 1.411 found
the current-SDK build compatible with PY-263.9005.85. The current SDK exceeds
the minimum target. The upper bound is intentional. The Gradle plugin upgrade
notice, deprecated API, shared index, IDE startup and verifier layout warnings
remain. Binary verification does not establish interactive compatibility.

## Maintenance - restored commit messages - 26 December 2026

The clean saved checkout was behind GitHub main. A fast-forward brought it to
`ece6aad62357367771391598b2d1369a70260405`. Only main was visible. No open PR
or active Actions run was visible. The selected Cloud instance had the project
and its cache. Its source configuration ID differed from the legacy ID in the
request. No separate coding-task inventory was available.

[JetBrains](https://data.services.jetbrains.com/products/releases?code=PY&latest=true&type=release)
listed PyCharm 2026.3.2 (PY-263.9005.85). The current and 2026.2.4 Linux SDKs
matched their published SHA-256 checksums. The declared range remains
`262.10968.92` through `263.*`. The stable [Codex 0.180.0 release](https://github.com/openai/codex/releases/tag/rust-v0.180.0)
is outside the audited CLI list. Direct policy probes confirmed rejection for
Linux, Windows and macOS (3/3). These were string checks. No native 0.180.0
audit was performed. The Linux 0.160.1 native CLI passed the loopback audit
(1/1) with fake authentication and synthetic data. No live account was used.

### Message freshness and workflow QA

An edit can leave the same text in the Commit window at a new document revision.
Two new groups in `IdeApiRounds` edit and restore the text through IDE write
actions. During model discovery the edit must stop the generation request.
During generation it must prevent the returned draft from overwriting the
restored message. Each test also requires one successful fresh retry. This
exercises the project service with an actual PyCharm Document, proxy selection
and deterministic backend. It does not simulate the native Undo command.

The pre-change API baseline passed 19/19 groups. The pre-change and candidate
current-SDK Gradle checks each passed 186/186 groups. Each API pass used a
separate PyCharm profile and synthetic Git project. The baseline committed and
pushed only to its own disposable local bare remote. The two new tests ran in
every candidate pass. The counts below are scenario groups, not user sessions.

| Pass | Focus | Passed / total | Failed |
| --- | --- | ---: | ---: |
| Baseline | Settings, tracked and mixed files, responses, typed edits, local push | 21/21 | 0 |
| 1 | Spaces, Unicode, UTF-8 and UTF-16 BOMs | 14/14 | 0 |
| 2 | Boundaries, ignored and sensitive paths, symlinks, size, index and tracking changes | 19/19 | 0 |
| 3 | Discovery, cancellation, synthetic timeout and protocol faults | 14/14 | 0 |
| 4 | Reentrant starts, stale selection and in-flight disposal | 15/15 | 0 |
| 5 | Repeated disk freshness and shared regressions | 19/19 | 0 |

The five additional rounds passed 81/81 groups. All six candidate processes
closed their projects and exited successfully (102/102 groups in total).
No in-scope production defect was confirmed.

A separate disposable API harness passed 12/12 groups, including missing Git,
missing Codex and simulated model unavailability. It is excluded from the
five-round total. The standard suite also covers partial hunks, malformed
encoding and model replies, real child-process timeout, cancellation and
descendant cleanup. Every provider response in the IDE was synthetic.

### Native UI boundary and setup issues

The packaged 1.1.18 plugin and a separate test companion loaded in current
PyCharm on a private Xvfb display. The fresh profile stopped at the PyCharm
User Agreement. No agreement was accepted. No native Settings or Commit action
completed. The experimental companion was kept outside the repository.
No Gradle plugin upgrade was needed for this attempt. Native click concurrency,
window closure in flight, dynamic unload, accessibility, macOS and Windows UI,
and live-provider behavior remain unverified. Headless reentrancy and disposal
cannot establish native background timing.

The initial offline build lacked compiler instrumentation dependencies. Two
launch attempts had no ZIP and the first companion descriptor omitted a platform
dependency. The initial verifier home was read-only. These setup failures are
excluded. A network-enabled build, corrected descriptor and writable verifier
home resolved the respective setup issues. Warnings included IDE service
overrides, slow workspace events, headless JCEF, repository synchronization, cache/model loading,
shared indexes, deprecated APIs, font cache access and verifier SDK layout.
The current SDK exceeds the minimum target. The bounded upper build remains
intentional. These warnings remain unresolved.

### Published distribution

GitHub [v1.1.18](https://github.com/nvxraM/CodexCommit/releases/tag/v1.1.18)
matched its uploaded SHA256SUMS:
`3ffec1ba6e35ca4c641a7b711b4d599313ae1769154d9ecc7f74f4e26d9fe0fb`.
Its ZIP passed Plugin Verifier 1.411 on current PyCharm (1/1). All 72 inner
JAR entries matched [Marketplace update 1232593](https://plugins.jetbrains.com/plugin/35249-codexcommit/versions/stable/1232593).
Authenticated reads showed 1.1.18 approved, listed and visible, no pending
update and `isModificationAllowed=false`. The returned metadata did not contain
detailed Marketplace verification results. Read access does not establish upload
rights. This regression and its documentation do not change the distributed
plugin. The existing release and Marketplace version remain in place.

### Final local checks

After round 5, the forced 2026.2.4 build passed 186/186 groups (34 core,
50 IDE boundary, 40 source archive, 62 release guard). No optional branch
was skipped. The disabled JUnit task is excluded. The archive audit, plugin
structure and configuration tasks completed. Only the manifest differed
inside the rebuilt JAR compared with GitHub. Plugin Verifier 1.411 reported
Compatible on 3/3 targets, PY-262.10968.92, PY-262.11879.98 and PY-263.9005.85.
The first invocation found only two SDK paths. The minimum SDK was checked
separately. Binary compatibility does not establish interactive behavior.

## Maintenance - valid executable Settings regression - 19 December 2026

Remote main was `79100c3cb397004bad30ebe7dd90d44c0a5968f5`. The retained checkout
was clean but older, so this run used a separate worktree at current main. GitHub
reported one branch, no open PRs and no active Actions runs. Baseline exact-commit
CI `48910720247` succeeded. Saved coding-task discovery and creation were not
exposed by the available tools. Other coding-task activity could not be checked.
The run used the selected retained Cloud instance; it did not establish the
availability of the older saved environment configuration named in the request.

Official stable feeds listed PyCharm **2026.3.2**, **PY-263.9005.85**
(17 December), and Codex **0.179.0** (17 December).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.179.0).
The current SDK matched its official SHA-256:
`966ab369e6426ec9e25c05586b3e85e306ee0281bf9e3b842fecd1a261594ffb`.
The 2026.2.4 build SDK also matched its official SHA-256:
`87d39ae1125f7298e8f8c4b96aac836043eb15053f8dc5d7c52356eaab5762a8`.
The declared IDE range remains `262.10968.92` through `263.*`.
A direct policy probe passed **3/3 checks** confirming that Codex 0.179.0 is
refused on Linux, Windows and macOS. Current-stable Codex execution remains
unsupported. No native policy audit of 0.179.0 or new CLI support is claimed.

### One addition and workflow QA

The maintained IDE-API harness now tests a valid executable path through the
actual Settings component, Apply, Reset, disposal and UI recreation. The path
contains spaces and Unicode. Apply must trim surrounding whitespace, retain the
path and clear the modified state. Reset and a recreated UI must display that
same saved setting. A copied native JDK launcher supplies the file-format fixture;
it is never executed. This complements the invalid-path regressions and guards
against rejecting or losing a valid user preference. It does not test Codex
execution, a native file-picker click, or persistence across an IDE restart.
The test restores the original setting and disposes the UI. No in-scope plugin
defect was confirmed. Production code, version and CLI allowlist are unchanged.

The pre-change Gradle suite passed **186/186 groups**: 34 core, 50 IDE boundary,
40 source archive and 62 release guard; zero optional skips. Its valid actual
PyCharm 2026.3.2 API baseline passed **18/18 groups**.
The candidate full Gradle check/build on the current SDK also passed **186/186**.
Each candidate API process used separate config/system/plugin/log/home/XDG
directories and a disposable synthetic Git repository. Selections were proxies,
message fields were actual IDE Documents, and provider responses were deterministic
substitutes. No private project content was used.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Candidate baseline | Valid/invalid Settings paths, tracked add/delete/rename, mixed selection, typed message, responses, local commit/push | 19/19 | 0 |
| Round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 12/12 | 0 |
| Round 2 | Path/symlink boundaries, ignored/sensitive/large files, pending tracked/ignored status and index preservation | 17/17 | 0 |
| Round 3 | Discovery and request faults, cancellation, synthetic timeout and protocol errors | 12/12 | 0 |
| Round 4 | Reentrant starts, selection freshness and in-flight disposal | 13/13 | 0 |
| Round 5 | Repeated disk freshness and shared regressions | 17/17 | 0 |

The five additional rounds passed **71/71 groups**; the candidate total was
**90/90**. All six processes closed their projects and exited successfully. Every
round includes the new valid-path regression and existing shared regressions.
The commit/push test used only a disposable local bare remote. Core/boundary
checks separately cover partial selections, malformed encoding, selection/patch
limits, missing Git/CLI/model setup and real subprocess timeout, cancellation and
cleanup. These finite scenario groups contain multiple assertions; they are not
independent user sessions or a measurement of a user-wide failure rate.

### Final gates and existing distribution

After all five additional rounds, a forced full Gradle suite on the 2026.2.4 SDK
passed **186/186 groups**, zero optional skips. Build, archive audit, structure and
configuration checks completed. The ordinary JUnit task is disabled and is not
counted as passed. Official Plugin Verifier **1.411** reported **Compatible** for
the final production ZIP on **PY-262.10968.92**, **PY-262.11879.98** and
**PY-263.9005.85**: **3/3** offline targets. The downloaded, published 1.1.18 ZIP
also passed a separate current-stable verification: **1/1** target. Binary/API
compatibility does not establish native UI or account behavior.
The 75-file source allowlist passed. Gitleaks 8.30.1 found no leaks in the
reviewed working tree. This scan does not prove that every secret is absent.

The native Linux Codex 0.160.1 loopback audit passed **1/1 group** with fake
authentication and synthetic content. It checked model discovery, exact selected
prompt, empty tools, unrelated canary exclusion and absence of prompt/draft/test-key
persistence. It made no external model request and does not test model resistance
to prompt injection. **Zero authenticated live-provider groups were attempted.**

Marketplace plugin **35249**, update **1232593**, remains **1.1.18**, approved,
listed and visible. The version list contained no newer version; listing metadata
reported no unapproved update. The configured token binding was ready and was
used for the read requests. The read responses do not establish upload permission;
listing metadata reported `isModificationAllowed=false`. No upload was attempted.
Detailed Marketplace server verification reports were not available in the returned
update metadata. Marketplace approval is separate from local verification.

GitHub's existing v1.1.18 ZIP matched its uploaded SHA256SUMS:
`3ffec1ba6e35ca4c641a7b711b4d599313ae1769154d9ecc7f74f4e26d9fe0fb`.
Its inner JAR has the same names and contents as the Marketplace ZIP. The rebuilt
production JAR differs from that published JAR only in `META-INF/MANIFEST.MF`.
This test/documentation-only change does not warrant a new binary release or a
duplicate Marketplace upload. Existing immutable assets and tags were preserved.
Remote commit and exact-commit CI results are checked separately after the push.

### Gaps, warnings and invalid setup trials

This chat had no desktop-control tool. **Zero native workflow groups completed.**
The earlier fresh-profile agreement boundary remains unverified. Native Settings
and Commit click-through, asynchronous click concurrency, project-close timing,
dynamic unload/reload, theme/scaling/accessibility, Windows/macOS UI operation,
authenticated generation and current-stable CLI policy remain untested. Headless
reentrancy and disposal do not prove native background-thread interleavings.
No installed plugin, active user IDE, research project or credential was changed.

IDE logs retain a bundled ProjectStoreFactory override warning, JCEF headless
notice, Git-repository synchronization warnings, asynchronous cache/model-loading
warnings and incompatible bundled shared-index warnings. They remain unresolved
and are not declared harmless. Verifier SDK-layout warnings and the bounded upper
build warning remain. The current-SDK build additionally warns about its target
being newer than the declared minimum; the final build uses the minimum-range SDK.
Gradle plugin 2.20.1 was advertised; this run retains 2.19.0. The maintained harness
uses deprecated IDE APIs; no new production API change was made.

An initial harness path was absent, and the shell build helper had no bundled JDK
at that cached path. Two subsequent harness launches used unit-test mode, which
excluded required bundled VCS/Git plugins and produced no scenario report. The
corrected launch omitted unit-test mode and passed the pre-change baseline and
all six candidate passes. A current-SDK offline Gradle attempt lacked its compiler
instrumentation dependency; the network-enabled retry passed. One verifier metadata
URL returned 404, and an unsupported help command performed no verification. The
corrected official release download and verifier commands succeeded. These setup
failures are excluded from scenario denominators. Raw logs remain outside the
repository. No full compatibility or universal reliability claim follows.

## Maintenance - Settings validation regression - 12 December 2026

The source baseline was `a40ff5aa05b6e5af98079196b5dd4a9f6258c602` on remote main. The clean saved checkout was
fast-forwarded before a separate maintenance branch was created. Main was the only
remote branch. GitHub reported no open PRs or active Actions runs. Its latest
release was v1.1.18; baseline CI `47462915956` succeeded. The available tools did
not expose saved coding-task discovery or creation, so activity in other coding
tasks could not be checked. This run used the selected retained Cloud workspace.

The official stable feeds listed PyCharm **2026.3.1**, **PY-263.8311.194**
(7 December), and Codex **0.177.3** (11 December).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.177.3).
The current SDK download matched its official SHA-256:
`7f752e01cb46f2d62849379ba297b59254defd13ed092ba038e30696c10a6fc4`.
The supported IDE range remains `262.10968.92` through `263.*`.
A direct policy probe confirmed refusal of Codex 0.177.3 for Linux, Windows and
macOS. No native policy audit of that version or execution support is claimed.

### One addition and workflow QA

The maintained IDE-API harness now tests invalid executable settings through the
actual Settings component, Apply and Reset methods. Relative paths, missing native
executables and a synthetic shell wrapper must be refused with a validation message.
Each failed Apply must retain the saved setting and pending input; Reset must restore
the saved path. The test restores the original setting and disposes its UI resources.
This guards configuration recovery without executing the wrapper. No plugin defect
was confirmed. Production code, version and CLI allowlist are unchanged.

The pre-change minimum-SDK Gradle suite passed **186/186 groups**: 34 core,
50 IDE boundary, 40 source archive and 62 release guard; zero skips.
Its actual PyCharm API baseline passed **17/17 groups**.
The candidate then used actual PyCharm 2026.3.1 APIs, separate config/system/plugin/
log/home/XDG directories and disposable synthetic Git repositories in every process.
Selections were proxies, message fields were actual IDE Documents, and provider
responses were deterministic substitutes. No private project content was used.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Candidate baseline | Settings validation, tracked add/delete/rename, mixed selection, typed message, responses, local commit/push | 18/18 | 0 |
| Round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 11/11 | 0 |
| Round 2 | Path/symlink boundaries, ignored/sensitive/large files, pending tracked/ignored status, index preservation | 16/16 | 0 |
| Round 3 | Discovery and request faults, cancellation, timeout and protocol errors | 11/11 | 0 |
| Round 4 | Reentrant starts, selection freshness and in-flight disposal | 12/12 | 0 |
| Round 5 | Repeated disk freshness and shared regressions | 16/16 | 0 |

The five additional rounds passed **66/66 groups**. All six candidate processes
closed their projects and exited successfully. Each round includes the new Settings
validation group and prior shared regressions. The local commit/push used a disposable
bare remote. Core/boundary checks separately cover partial selections, malformed
encoding, selection/patch limits, missing tools/configuration, content boundaries and
real subprocess timeout/cancellation/descendant cleanup.

After the five rounds, the forced final minimum-SDK Gradle suite passed
**186/186 groups**, zero skips; build, archive audit, structure and configuration
checks completed. The current-SDK Gradle check/build also passed **186/186**.
Official Plugin Verifier **1.411** reported **Compatible** for the final production
ZIP on **PY-262.10968.92** and **PY-263.8311.194**: **2/2** offline targets.
The ordinary JUnit task is disabled and is not counted as a passed test.
The current-SDK build warns that its target is newer than the minimum; the final
build uses the minimum SDK. Gitleaks 8.30.1 found no leaks in the reviewed tree.
This scan does not prove that every secret is absent.

### Security review, publication status and limits

The native Linux Codex 0.160.1 loopback security audit passed **1/1 group** using
fake authentication and synthetic content. It checked the selected prompt, empty
tools, unrelated canary exclusion and absence of prompt/draft/test-key persistence.
It made no external model request. This is separate from Settings workflow QA;
it does not test model resistance to prompt injection or current-stable CLI policy.
**Zero authenticated live-provider groups were attempted.**

Marketplace receipt **1232593** is now approved, listed and visible as **1.1.18**.
No newer Marketplace version was present. The existing GitHub release ZIP matched
its uploaded SHA256SUMS:
`3ffec1ba6e35ca4c641a7b711b4d599313ae1769154d9ecc7f74f4e26d9fe0fb`.
The Marketplace ZIP has different archive bytes, but its inner JAR entries have
identical names and contents to the GitHub release. No duplicate update was uploaded.
This test/documentation-only maintenance does not warrant a new binary release.

Native desktop-control tools were unavailable in this chat. **Zero native workflow
groups completed**; the previous fresh-profile agreement screen remains an unverified
acceptance boundary. Native click-through Settings/Commit flows, asynchronous click
concurrency, project-close timing, dynamic unload/reload, theme/scaling/accessibility,
Windows/macOS UI operation and authenticated generation remain untested. Headless
API reentrancy and disposal do not prove native thread interleavings.

The IDE logs retain bundled class-loading, asynchronous cache/model-loading,
Git-repository synchronization and incompatible bundled-index warnings. They were
not resolved or declared harmless. Verifier SDK-layout warnings and the bounded
upper-build configuration warning remain. The build plugin advertises 2.20.1;
this run retains 2.19.0. One verifier attempt used an unwritable default home and
performed no verification; the corrected run used an isolated writable home.
One obsolete verifier download URL returned 404. Two standalone policy-probe setup
attempts failed before the corrected probe ran. These are setup failures, excluded
from all passed scenario denominators. Raw logs and fixtures remain outside the
repository. No universal reliability or full compatibility claim follows.

## 1.1.18 - setup help in Settings - 5 December 2026

The source baseline was `a249b140474024f24439052ff89984c20f155f8c`.
Remote main was the only branch, with no open PRs or active Actions runs.
The saved checkout was clean and behind main. A separate maintenance branch
started at current main. No IDE or Gradle process was active at preflight.
Other saved coding-task activity was not exposed by the available tools.
Main was unprotected and the repository had no rulesets; protection was not changed.
The baseline exact-commit CI `46092963145` and release run `46093588884` succeeded.
GitHub's latest release was 1.1.17. The authenticated Marketplace list showed
1.1.17, receipt `1229558`, approved, listed and visible, with no newer update.
Version 1.1.18 had no existing tag, release or Marketplace entry at preflight.

The official stable feeds listed PyCharm **2026.3.0.2**, build **PY-263.7307.351**
(24 November), and Codex **0.174.0** (4 December).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.174.0).
The downloaded current SDK matched the official SHA-256:
`83f64231ac3032a4526a810aead197e87976e09558471bf9c940a1b8a6bab4bc`.
The release SDK, PyCharm 2026.2.4, also matched its official SHA-256:
`87d39ae1125f7298e8f8c4b96aac836043eb15053f8dc5d7c52356eaab5762a8`.
The supported range remains `262.10968.92` through `263.*`.
Current Codex 0.174.0 remains blocked pending a native policy audit.
Regression assertions also retain refusal of 0.173.0 and 0.172.0.
No current-stable Codex execution support is claimed.

### One addition and defect findings

Settings now has **Open setup guide**, a standard IDE BrowserLink to the public
user guide's requirements section. This gives users a direct path to supported
CLI versions and setup steps when a newer CLI is blocked. The public page and
requirements anchor were fetched successfully. The link has a descriptive tooltip
and accessible name. It opens only on user activation; no source content is attached.
Repeated UI creation/disposal checks verify the destination, enabled state,
accessible name and unchanged saved executable setting. Native activation remains untested.
No in-scope plugin defect was confirmed in the baseline or five additional rounds.
No other product addition was implemented.

### Baseline and five numbered additional rounds

The pre-change Gradle baseline passed **186/186 groups** on the saved minimum SDK:
34 core, 50 IDE boundary, 40 source archive and 62 release guard, with zero skips.
Its isolated PyCharm 2026.2.3 API baseline passed **16/16 groups**.
After the addition, the full suite passed **186/186** on both the minimum SDK
and the checksum-verified current SDK. The current candidate API baseline passed
**17/17 groups**, including the new setup link lifecycle group.

Each following round used actual PyCharm 2026.3.0.2 APIs in a fresh isolated
config/system/plugin/log/home profile and a disposable synthetic Git repository.
Commit selections were proxies; message fields were actual IDE Documents.
Provider responses were deterministic account-free substitutes, not live model responses.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Candidate API baseline | Settings, tracked add/delete/rename, mixed selection, response validation, typed message, local commit/push | 17/17 | 0 |
| Round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 10/10 | 0 |
| Round 2 | Path/symlink boundaries, missing/duplicate/ignored/sensitive/large files, pending tracked/ignored status, index preservation | 15/15 | 0 |
| Round 3 | Discovery fault/cancellation and request cancellation/timeout/protocol error | 10/10 | 0 |
| Round 4 | Reentrant starts, selection freshness during discovery and in-flight disposal/cancellation | 11/11 | 0 |
| Round 5 | Ten repeated disk-freshness checks and shared regressions | 15/15 | 0 |

The five additional rounds passed **61/61 groups**. All six current-SDK API
processes closed their disposable projects and exited successfully. Shared regressions
check selected unversioned additions, unchanged index, selection freshness, binary
refusal, empty `.gitkeep`, and three setup-link UI creation/disposal cycles.
The core/boundary suites separately cover partial selection, malformed encoding,
file-count/patch limits, secret contents, missing tools/configuration, malformed/empty
responses and real subprocess timeout, cancellation, descendant termination and cleanup.
The commit/push scenario used only a disposable local bare remote.
No private project content was sent to a provider.

The native Linux Codex **0.160.1** loopback audit passed **1/1 audit group** with fake
authentication, exact selected prompt, hostile synthetic patch, `tools=[]`, unrelated
canary exclusion and no prompt/draft/test-key persistence. It made no external model
request. This does not audit 0.174.0, test authenticated access, or prove model resistance
to prompt injection. **Zero authenticated live-provider groups were attempted.**

### Final gates and remaining limits

After all five rounds, a forced final Gradle regression on the checksum-verified
PyCharm 2026.2.4 release SDK passed **186/186 groups**, zero skips. Build, structure,
configuration and release archive guards completed. A further minimum-SDK isolated
API regression passed **17/17 groups** after those rounds.
Official Plugin Verifier **1.411** reported **Compatible** for the final production ZIP
on **PY-262.10968.92**, **PY-262.11879.98** and **PY-263.7307.351**.
These final verifier checks used offline mode and downloaded no dependencies.
The local final candidate SHA-256 was:
`fd3da58987e1d8e021d7f3f1bba9d83b4bc19395211814539df365d2db814bf4`.
The GitHub workflow rebuilds the exact commit, so its asset digest is checked separately.
The 75-file source allowlist passed. Gitleaks 8.30.1 found no leaks in the source tree
and extracted textual JAR resources. ReleaseAudit checked the binary archive boundary.
These checks do not prove that every secret is absent.
Exact-commit hosted CI, release asset download/checksum verification and Marketplace
submission are checked and reported separately from this source verification record.
Marketplace receipt is not approval or native UI acceptance.

The fresh native Linux PyCharm launch reached the JetBrains user-agreement screen.
The terms were left unaccepted. A screenshot is retained in the external QA workspace.
Only disposable IDE/display processes were stopped. **Zero native workflow groups
completed.** Native Settings link activation, external browser launch, file picker,
Commit toolbar, asynchronous click concurrency, project-close timing, dynamic
unload/reload, theme/scaling/accessibility and authenticated model generation remain
untested. Native Windows/macOS execution was not run. macOS Codex execution remains blocked.
The headless reentrant and disposal checks do not establish native thread interleavings.

The first API launch omitted the starter command ID and failed before scenarios ran.
The disposable extension registration was corrected; the baseline and following rounds
then passed. The first current-SDK Gradle attempt used offline mode and lacked its
compiler instrumentation dependency; online resolution completed the build.
Verifier usage probes with unsupported/missing arguments did not perform verifications.
These setup attempts are excluded from completed scenario denominators.
IDE logs retain bundled class-loading, ML model and external-service diagnostics;
these were not resolved or declared harmless. The candidate baseline also logged a
font-cache warning; following harness profiles explicitly isolated XDG cache paths.
Verifier SDK-layout warnings about missing optional classpath entries remain.
The bounded upper-build warning remains. The current-SDK compile check warns that
its target is newer than the minimum; release compilation uses PyCharm 2026.2.4.
Gradle plugin 2.20.1 was advertised; this run retains 2.19.0.
Raw logs, launch scripts, reports and synthetic fixtures remain outside the repository.
The installed plugin, active profiles, real projects, settings and credentials were preserved.
No universal reliability or full-platform acceptance claim follows from these finite checks.

## 1.1.17 - automatic discovery control - 28 November 2026

The source baseline was `966d9fd3f52f5fd95042d25fe2f67b074863a2e3`.
Remote main was the only branch. No open PR or active Actions run was found.
The baseline exact-commit build run `44848856857` had succeeded.
GitHub's latest release was 1.1.16. The authenticated Marketplace update list showed
1.1.16, update `1220148`, approved, listed and not hidden, with no newer entry.
No existing release, tag or Marketplace update was overwritten.

Official stable checks found PyCharm **2026.3.0.2**, build **PY-263.7307.351**
(24 November), and Codex **0.172.0** (24 November).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.172.0).
The downloaded PyCharm SDK matched the official SHA-256:
`83f64231ac3032a4526a810aead197e87976e09558471bf9c940a1b8a6bab4bc`.
The bounded IDE range remains `262.10968.92` through `263.*`.
Codex 0.172.0 remains blocked pending a native policy audit. A regression checks its
refusal. No support for current-stable Codex execution is claimed.

### Addition and confirmed fix

Settings now has a **Use PATH** button beside the native executable picker.
It clears the pending path and moves focus to the field. The stored setting changes
only on Apply. Reset restores the stored value. An actual IDE-API regression checks
these transitions, unchanged saved state before Apply and repeated button use.
This makes returning from a custom executable to automatic discovery easier.
The user guide now describes the existing CLI requirements for current plugin versions.

The current SDK build exposed missing VCS compile dependencies. The local Gradle SDK
configuration now includes the separate `com.intellij.platform.vcs` plugin when present,
and the VCS core and shared modules explicitly. Production compilation then passed.
No change to source-selection, provider or credential behavior was needed.

### Baseline and five numbered rounds

The full Gradle baseline passed **186/186 groups** on the saved PyCharm 2026.2.3 SDK:
34 core, 50 IDE boundary, 40 source archive and 62 release guard, with zero optional skips.
Each following pass used actual PyCharm 2026.3.0.2 APIs in a fresh isolated profile
and disposable synthetic Git repository. Selections were proxies and message fields
were actual IDE Documents. Provider responses were deterministic account-free substitutes.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| API baseline | Settings, tracked add/delete/rename, mixed selection, response validation, typed message, local commit/push | 16/16 | 0 |
| Round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 9/9 | 0 |
| Round 2 | Path boundaries, missing/duplicate/ignored/sensitive/large files, symlink escape, pending tracked/ignored status, index preservation | 14/14 | 0 |
| Round 3 | Discovery faults/cancellation and request cancellation/timeout/protocol error | 9/9 | 0 |
| Round 4 | Reentrant starts, selection freshness during discovery and in-flight disposal/cancellation | 10/10 | 0 |
| Round 5 | Ten repeated disk-freshness checks and shared regressions | 14/14 | 0 |

Total: **72/72 IDE-API groups**, including **56/56** across the five extra rounds.
All six completed processes closed their synthetic projects and exited successfully.
Shared regressions checked exact unversioned additions, unchanged Git index, selection
freshness, binary refusal and empty `.gitkeep` files. The core/boundary suites separately
cover partial selection, malformed encoding, selection limits, missing tooling/settings,
secret content and real subprocess timeout/cancellation/cleanup. The local push used
only a disposable bare remote. No private project content was sent to a provider.

The native Linux Codex **0.160.1** loopback audit passed with fake authentication,
a hostile synthetic patch, exact selected prompt, `tools=[]`, unrelated-canary exclusion
and no prompt/draft/test-key persistence. It made no external model request.
It does not test Codex 0.172.0, authenticated providers or model prompt-injection resistance.

### Final gates and limits

After the five rounds, the final full Gradle suite passed **186/186 groups** again
with zero optional skips on the minimum PyCharm 2026.2.3 SDK. The complete suite also
passed **186/186** on the checksum-verified current 2026.3.0.2 SDK. Build, structure,
configuration and package/source guards passed. A separate offline local SDK build
compiled production/tests on 2026.3.0.2 and passed its **84/84** core/boundary groups.
The 75-file source allowlist passed. Gitleaks 8.30.1 found no leaks in source and
extracted textual JAR resources; binary archive checks ran separately in ReleaseAudit.
These checks do not prove that all secrets are absent.

Official Plugin Verifier **1.411**, in documented offline mode, reported **Compatible**
for the final Gradle candidate on **PY-262.10968.92**, **PY-262.11879.98**
and **PY-263.7307.351**.
No dependencies were downloaded by those verifier runs. This checks binary/API compatibility.
The declared PyCharm 2026.2.4 SDK also matched its official SHA-256:
`87d39ae1125f7298e8f8c4b96aac836043eb15053f8dc5d7c52356eaab5762a8`.
Its final full Gradle suite passed **186/186** with zero optional skips, plus build,
structure and configuration checks. This build produced the candidate verified on all
three IDEs above. Candidate ZIP SHA-256:
`f8f90971791f6591ed8a426a1ae5ef94e3e2a105b78961eecc0eced74bc41475`.
The GitHub release workflow rebuilds the exact commit; its asset checksum is recorded separately.
The bounded upper-build warning remains. The current-SDK build also warns that its
compile target is newer than the minimum supported build; the release compile baseline
remains 2026.2.4. Gradle plugin 2.20.1 is available; this run retains 2.19.0.
Verifier SDK-layout warnings about missing optional classpath entries remain unresolved.
Exact-commit CI, GitHub release asset checks and Marketplace receipt are checked separately.
Marketplace submission is not approval or native UI acceptance.

The native fresh-profile launch reached the JetBrains user-agreement screen.
The terms were left unaccepted. A screenshot is retained outside the repository.
Only owned disposable IDE/display processes were stopped. **Zero native workflow
groups completed.** Native Settings button/picker acceptance, production Commit toolbar,
asynchronous click concurrency, project-close timing, dynamic unload/reload,
GUI theme/scaling/accessibility and authenticated live-provider generation remain untested.
The IDE API checks do not establish native thread interleavings. Windows/macOS native
execution and UI acceptance were not run. macOS Codex execution remains blocked.

Initial harness launches failed setup: bundled plugins were absent from the test-mode
path, a licensed IDE launch lacked a license, or test mode required an unavailable
TestProjectManager class. The corrected command-line harness explicitly loaded bundled
plugins and kept the paid Ultimate plugin disabled. It used the free IDE API components;
no agreement, license or provider authentication was supplied or bypassed.
An initial CLI audit selected a directory instead of its executable; the corrected native
binary audit passed. Early SDK build attempts exposed the missing VCS dependencies;
an offline instrumentation attempt lacked its compiler dependency. These setup failures
are excluded from completed scenario denominators. A partial-download assembly assertion
was corrected before the SDK's complete official checksum was verified.
The verifier's first help attempt used an unwritable default home; subsequent runs used
an isolated writable home. None of these attempts is counted as a plugin assertion pass.
IDE logs include bundled ML/coroutine/class-loading and external-service diagnostics.
They remain unresolved diagnostics, not proven harmless or counted as failed assertions.
No universal reliability or full-platform acceptance claim follows from these finite checks.
The user's installed plugin, active profiles, settings, projects and credentials were preserved.

## Maintenance - pending selection regressions - 21 November 2026

Official stable checks found PyCharm **2026.3.0.1**, build **PY-263.7307.329**
(19 November), and Codex **0.171.0** (20 November).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.171.0).
The source baseline was `37819a437de22a847c5a24edc1df7bf268e5d496`.
Remote main had no open pull requests or active GitHub workflows. Only main was listed.
Saved coding-task activity was not available through this task's tools.
The authenticated Marketplace list showed **1.1.16**, update **1220148**, approved,
listed and not hidden, with no newer entry. The published GitHub version was also 1.1.16.
The IDE range remains `262.10968.92` through `263.*`.
Codex 0.170.0 and 0.171.0 remain blocked pending native policy audits.
New regressions check their refusal. No current-stable Codex execution support is claimed.

### Useful addition

Two actual IDE-API regressions check pending unversioned selections after another
operation stages or ignores the selected file. Both first check the eligible state,
then confirm that the same unchanged file becomes stale. Both check that validation
preserves the Git index. Each test restores its synthetic fixture state.
These tests protect the existing stale-result guard. No production defect was confirmed.
This change adds tests and verification documentation only. It does not change plugin
runtime code or metadata. Version 1.1.16 is retained; no new binary release or duplicate
Marketplace submission is warranted for this test-only maintenance.

### Baseline and five additional rounds

The full Gradle baseline passed **186/186 groups**: 34 core, 50 IDE boundary,
40 source archive and 62 release guard, with zero optional skips.
Build, structure and project-configuration tasks passed on the cached 2026.2.3 SDK
and the declared 2026.2.4 SDK. A separate local build compiled production and test
sources on the new 2026.3.0.1 SDK and passed its **84/84** core/boundary groups.
The downloaded SDK matched JetBrains' official SHA-256:
`277b7f1197495fa9dd4c8e2337783c7417188a2a3810fd5b979b9fefcbd49084`.

Each round below used actual PyCharm 2026.3.0.1 APIs in a separate disposable profile
and synthetic Git project. Selections were proxies, messages were actual IDE Documents,
and provider responses were deterministic account-free substitutes.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Baseline | Settings, tracked add/delete/rename, mixed selection, responses, typed message, local commit/push | 15/15 | 0 |
| Additional round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 9/9 | 0 |
| Additional round 2 | File boundaries, symlink escape, pending tracked/ignored transitions and index preservation | 14/14 | 0 |
| Additional round 3 | Discovery faults/cancellation and request cancellation/timeout/protocol error | 9/9 | 0 |
| Additional round 4 | Reentrant starts, discovery selection freshness and in-flight disposal/cancellation | 10/10 | 0 |
| Additional round 5 | Ten disk-freshness repetitions and shared regressions | 14/14 | 0 |

Total: **71/71 IDE-API groups**, including **56/56** in the five additional rounds.
All six processes closed their synthetic projects and exited successfully.
The full suite also checks partial selection, malformed text, missing Git/CLI/model
setup and real local subprocess timeout, cancellation and cleanup. The commit/push
scenario used only a disposable local bare remote. No private project content was sent.
The existing native Linux Codex **0.160.1** passed its loopback integration audit with
fake authentication and synthetic input: automatic model discovery, exact prompt,
`tools=[]`, unrelated-canary exclusion and no prompt/draft/test-key persistence.
This does not test the current stable CLI or an authenticated provider.

### Final checks and limits

After all five extra rounds, the final full Gradle suite passed **186/186 groups**
again with zero optional skips. Build, structure and project-configuration tasks passed.
The 75-file source allowlist also passed. The local production ZIP SHA-256 is
`1257b5da417348cf02e49c4e211f111e2d69823cca2b8466a69b63d53ba1e1fe`.
The existing released ZIP and its checksum were downloaded and verified:
`b6c86c02318f7caaa95b7dbc0348b13c4965e1a3b12eec595da484d59997efe7`.
The local/released JARs have the same 65 entries. Only `META-INF/MANIFEST.MF`
differs, recording the build host and JDK. Production classes and resources match.
No released tag or asset was changed. Exact-commit CI is verified separately.

Official Plugin Verifier **1.411**, in documented offline mode, reported **Compatible**
for the Gradle production ZIP on **PY-262.10968.92**, **PY-262.11879.98**
and **PY-263.7307.329**. The existing released ZIP also passed on **PY-263.7307.329**.
No dependencies were downloaded. This checks binary/API compatibility.
Detailed Marketplace server verification reports were not retrieved through the update API.
The bounded upper-build warning remains. The build reports Gradle plugin 2.20.1
available; this maintenance retains 2.19.0.
Verifier SDK-layout warnings about missing optional classpath entries remain unresolved.
The networked verifier could not retrieve documented API changes or some optional
IDE dependencies. Its owned process was stopped after the offline pass completed.
Its diagnostics are separate from the completed offline results.
A preliminary local build started before SDK extraction finished and failed setup.
Verifier argument/home discovery attempts also failed setup. None counts as a plugin test.
No invalid IDE-API trial entered the completed-round denominators.
IDE logs contain bundled ML model/class-loading and external-service connection warnings.
They are retained as unresolved diagnostics, not counted as plugin assertion failures.

Native launch in a fresh isolated profile reached the JetBrains user-agreement screen.
The terms were left unaccepted. A screenshot was retained outside the repository.
Only the owned disposable IDE/display processes were stopped.
**Zero native workflow groups completed.** Native toolbar and file-picker use,
asynchronous click concurrency, project-close timing, dynamic unload, GUI accessibility,
Windows/macOS operation and authenticated live-provider responses remain untested.
No universal reliability or full compatibility claim follows from these scenario groups.
The user's installed plugin, active IDE, projects, settings and credentials were preserved.

## 1.1.16 - executable selection - 14 November 2026

Official stable release checks found PyCharm **2026.3**, build **PY-263.7307.206**
(5 November), and Codex **0.169.0** (13 November).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.169.0).
Remote main and the clean source baseline were `32490612611b2a68d89835ae3e03310d9c9731d9`.
The remote had one branch, no open pull request and no active workflow.
Marketplace update **1214287**, version **1.1.15**, was approved, listed and not hidden.
The authenticated version list contained no newer update. That version was not uploaded again.
The IDE range remains `262.10968.92` through `263.*`.
Codex 0.167.0, 0.168.0 and 0.169.0 remain blocked. Regressions confirm their refusal.
No new CLI support or policy-audit result is claimed.

### Addition

Settings now offers the IDE file picker for the native Codex executable.
This reduces manual path entry, including paths with spaces. The existing native
executable validation still runs on Apply. Blank paths still enable discovery.
The label identifies its text field for accessibility. UI disposal releases the picker.
An actual IDE-API regression checks invalid-path refusal, unchanged stored settings,
reset, blank-path application and the label target. It does not click the native picker.

### Baseline and five additional rounds

The baseline passed **186/186 groups**: 34 core, 50 IDE boundary, 40 source archive
and 62 release guard, with zero optional skips. The full Gradle check, build, structure
and project-configuration tasks passed against the installed 2026.2.3 SDK.
Compilation and the 84 core/boundary groups passed against the checksum-verified
PyCharm 2026.3 SDK. The production compile baseline remains 2026.2.4 in CI.
These are scenario groups with multiple assertions, not independent user sessions.

Each following run used actual PyCharm 2026.3 APIs in its own disposable profile
and synthetic Git repository. Selection objects were proxies; message fields were
actual IDE Documents. Backends were deterministic, synthetic and account-free.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Baseline | Settings picker, tracked add/delete/rename, mixed selection, responses, typed message, local commit/push | 15/15 | 0 |
| Additional round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 9/9 | 0 |
| Additional round 2 | Missing, duplicate, ignored, sensitive and large files; symbolic link escape | 12/12 | 0 |
| Additional round 3 | Discovery faults/cancellation, request cancellation, synthetic timeout/protocol error | 9/9 | 0 |
| Additional round 4 | Reentrant starts, discovery selection freshness, in-flight disposal/cancellation | 10/10 | 0 |
| Additional round 5 | Ten repeated disk-freshness checks and shared regressions | 14/14 | 0 |

Total: **69/69 IDE-API groups**, including **54/54** in the five additional rounds.
All six runs closed their synthetic projects and exited successfully.
Each extra round also checked selected additions with an unchanged index, selection
freshness, binary refusal and empty `.gitkeep`. The core/boundary suite covers partial
selection, malformed text, missing Git/CLI/model setup and real local subprocess
timeout, cancellation and cleanup. Only a disposable local remote was used for
commit/push QA. No private project content was sent to a provider.

### Final artifact gates

After the five additional rounds, the full Gradle suite passed **186/186 groups**
again with no optional skips. A further full build against the checksum-verified
2026.2.4 SDK also passed **186/186**. Build, plugin structure, configuration and release
archive checks passed. The bounded `until-build` warning remains. The build also
reported that Gradle plugin 2.20.1 is available; this release keeps 2.19.0.
Official Plugin Verifier **1.411** reported **Compatible** for the production ZIP on
**PY-262.10968.92**, **PY-262.11879.98** and **PY-263.7307.206**. SDK layout warnings
about optional missing classpath entries remain recorded separately. This checks binary/API
compatibility, not native UI behavior. The local production ZIP SHA-256 is
`1257b5da417348cf02e49c4e211f111e2d69823cca2b8466a69b63d53ba1e1fe`.
The release workflow rebuilds the exact commit and supplies the released ZIP checksum.
The two Gradle SDK builds have identical JAR entries except their SDK-specific manifest.
The 75-file source allowlist passed. Gitleaks 8.30.1 found no leaks in the reviewed
source, extracted JAR resources or 30-commit existing history. The archive guard also
checked packaged classes. These checks do not prove that all secrets are absent.
GitHub exact-commit CI, release asset checks and Marketplace receipt are verified separately.
Marketplace approval is not treated as evidence of native GUI acceptance or a security audit.
Detailed Marketplace server verification reports were not retrieved through the update API.

### Gaps and setup diagnostics

A networked Gradle attempt stalled during dependency retrieval and was stopped.
The corrected cached-SDK Gradle run passed. An offline 2026.2.4 build then lacked
its Java instrumentation dependency. The network-enabled retry passed. These setup
failures are not failed plugin groups.
Verifier command discovery used invalid arguments and then the default unwritable home.
Those attempts executed no plugin verification and are excluded from valid results.
IDE startup logged bundled-plugin and external-service diagnostics. Boundary rendering
logged unavailable writable font caches. These warnings remain separate from assertions.
They are not declared harmless. No invalid IDE-API trials entered the denominators.

Native GUI QA reached the JetBrains user-agreement screen in a fresh isolated profile.
The terms were left unaccepted. A screenshot was retained outside the repository and
only the owned IDE/display processes were stopped. **Zero native scenario groups completed.**
Native picker click-through, production Commit-toolbar behavior, native asynchronous
concurrency and project-close timing remain blocked, not passed.
Authenticated live-provider responses, native macOS, Windows 0.166.0, dynamic unload,
and UI theme/scaling/accessibility acceptance remain untested. Headless reentrancy
and synthetic timeout exceptions do not establish native thread interleavings or live
provider behavior. No universal compatibility or reliability claim follows from these results.
No installed plugin, active user IDE profile, private research source or credential was changed.

## 1.1.15 - compatibility maintenance - 7 November 2026

Fresh official stable checks found PyCharm 2026.3, build `PY-263.7307.206`
(released 5 November), and Codex CLI 0.167.0 (released 6 November).
Sources: [JetBrains release API](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release)
and [Codex release](https://github.com/openai/codex/releases/tag/rust-v0.167.0).
The source baseline and remote main were `6c7fae8a8c2739aa0e54ffeb52c89459baf0504b`.
The public remote had one branch, no open PR and no active workflow. GitHub 1.1.14
was latest. The authenticated Marketplace API showed update 1209249 approved,
listed and not hidden, with no newer update in the returned version list.

### Addition and confirmed repair

Settings now shows the audited native CLI versions before generation. This helps
users choose an accepted CLI without first triggering a failed request. The label
uses the runtime allowlist constant. An actual IDE-API test checks the label and
confirms that opening Settings does not mark configuration modified.

PyCharm 2026.3 moved VCS implementation classes to `platform-vcs-plugin`.
The local SDK build helper omitted this directory and failed compilation.
It now includes that exact bundled directory alongside the existing Git directories.
Compilation, 34 core groups, 50 boundary groups and the archive audit then passed
against the downloaded 2026.3 SDK. Its official archive SHA-256 matched
`70d448ee1aa2a60234a6135b7ef9af6403fb691c26446113d587ccee06f6b813`.
The Gradle build stays on 2026.2.4 to retain its earlier API baseline. The declared
upper build is now `263.*`; the lower build remains `262.10968.92`.
Codex 0.167.0 remains blocked pending a source and native policy audit. A regression
checks its refusal. No new CLI compatibility claim follows from this maintenance.

### Baseline and five additional rounds

The full Gradle baseline passed **186/186 scenario groups**: 34 core, 50 IDE boundary,
40 source archive and 62 release guard, with zero optional skips. These are finite
scenario groups with multiple assertions, not independent user sessions.
The actual PyCharm 2026.3 API harness then ran in separate disposable profiles and
synthetic Git repositories. Selection objects were proxies; commit messages were
actual IDE Documents. Backend responses were synthetic and account-free.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Baseline | Tracked add/delete/rename, mixed selection, responses, typed message, Settings, disposable local push | 14/14 | 0 |
| Additional round 1 | Spaces, Unicode, UTF-8 BOM and UTF-16LE/BE BOM | 9/9 | 0 |
| Additional round 2 | Boundaries, missing/duplicate/ignored/sensitive/large files and symlink escape | 12/12 | 0 |
| Additional round 3 | Discovery errors/cancellation, request cancellation, synthetic timeout/protocol error | 9/9 | 0 |
| Additional round 4 | Reentrant starts, discovery selection freshness, in-flight disposal/cancellation | 10/10 | 0 |
| Additional round 5 | Ten repeated disk-freshness checks plus shared regressions | 14/14 | 0 |

Total: **68/68 IDE-API groups**, including **54/54** in the five additional rounds.
Each extra round includes selected-addition/index, selection-freshness, binary and
empty-file regressions. The full suite also covers partial selection, malformed text,
missing Git/CLI/model setup and real local-process timeout, cancellation and cleanup.
The existing native Linux Codex 0.160.1 passed the loopback CLI audit with test model
`gpt-5.4`: `tools=[]`, exact prompt, no unrelated canaries in body/headers and no
prompt/draft/key persistence. Only fake authentication and synthetic content were used.

### Final artifact gates

After the five additional rounds, the final full Gradle suite again passed
**186/186 groups**, with zero optional skips. Build, plugin structure, project
configuration and archive audit completed. The configuration checker retains the
bounded `until-build` warning. Official Plugin Verifier **1.411** reported
**Compatible** for the production ZIP on **PY-262.10968.92**, **PY-262.11879.98**
and **PY-263.7307.206**. This is binary/API compatibility, not native UI acceptance.
The production ZIP SHA-256 is
`5d66743018d717d78e448ba60f3a733d665fbba947bb02407f7e7264974c1e6d`.
The GitHub release workflow rebuilds the exact source and publishes its checksum.
The source allowlist accepted all **75 files**. Gitleaks 8.30.1 found no leaks in
the allowlisted source and extracted JAR resource scans. The archive audit also
checked packaged class data. These checks cannot prove the absence of every secret.
The same baseline and five numbered rounds were repeated using the production
Gradle JAR compiled against 2026.2.4, loaded into actual PyCharm 2026.3. They again
passed 14/14, 9/9, 12/12, 9/9, 10/10 and 14/14 groups: another **68/68**.
This specifically checks the older compile baseline on the new runtime. The test
extension and classes exist only in the disposable sandbox copy.
The pre-publication Git history scan also found no leaks across 29 existing commits.
Hosted CI, GitHub publication and Marketplace receipt are verified separately.

### Invalid setup attempts and coverage gaps

An initial local build started before SDK extraction completed and did not compile.
Three IDE launcher attempts did not execute a round: unit-test mode excluded bundled
plugins; a missing default filesystem-provider setting stopped startup; and an unexpanded
SDK-home placeholder prevented provider loading. Corrected isolated launches produced
the counts above. These setup failures are excluded from valid QA denominators.

Native GUI QA reached the JetBrains user-agreement screen in a fresh profile.
The agreement was left unaccepted and the isolated process was stopped. **0 native
scenario groups completed; native GUI QA is blocked, not passed.** The successful
headless rounds do not establish native asynchronous timing or production toolbar behavior.
Startup logged bundled-plugin dependency issues, unavailable external Marketplace requests,
and font-cache warnings. The native attempt also logged dconf cache write refusals.
Verifier SDK layout warnings concern missing optional entries. These diagnostics remain
separate from plugin assertion results; they are not declared harmless.

Authenticated provider responses, Codex 0.167.0, Windows 0.166.0, native macOS,
full native Commit-toolbar acceptance, UI theme/scaling/accessibility, dynamic unload,
and native project-close concurrency remain untested. macOS CLI execution stays blocked.
No user project, installed plugin, settings or credentials were changed. No private
project content was transmitted. No universal reliability or user failure-rate claim is made.

## 1.1.14 - compatibility maintenance - 31 October 2026

Official stable releases checked during this run:

- [PyCharm 2026.2.4](https://data.services.jetbrains.com/products/releases?code=PCP&latest=true&type=release), build `PY-262.11879.98`, released 30 October.
- [Codex CLI 0.166.0](https://github.com/openai/codex/releases/tag/rust-v0.166.0), released 29 October.

The source baseline was `0291a5938ef41aea0c71a1c297a811726ab02b99`.
The remote had one branch, no open pull requests and no running CI job.
The latest GitHub release was 1.1.13. Marketplace update 1200873 was approved,
listed and visible. Its range was `262.10968.92` through `262.*` and included PyCharm 2026.2.4.
The candidate keeps this bounded range and builds against 2026.2.4.

### Confirmed changes

The original cleanup killed a subprocess and its descendants immediately together.
On this container, the existing descendant regression failed twice because a terminated
child became an orphan zombie under a non-reaping PID 1. Cleanup now gives the parent
up to 250 ms, within the existing cleanup deadline, to reap terminated children before
stopping the parent. The existing real-process cancellation regression then passed.

A native mouse-input test exposed `SlowOperations` on the EDT in
`ChangeSnapshot.checkedPath`, through `FilePath.getFileType` and VFS record loading.
The service now loads selected file metadata in a background task under a read action.
It rechecks the selection and typed message before the EDT snapshot.
It retains the path, file-type, symbolic-link, sensitive-content, ignore and partial-selection checks.

Codex 0.166.0 was blocked by the old exact-version gate. Its tagged model schema,
tool registration, configuration loading and provider defaults were inspected.
The unchanged restricted profile passed the real Linux native-CLI loopback audit.
The audit used fake authentication, hostile synthetic diff text and local response data.
The request contained `tools=[]`, the exact reviewed prompt, and the requested model ID.
Unselected-file, instruction, configuration, skill, environment and home-path canaries
were absent from the body. Unrelated canaries were absent from headers. Fake authentication
appeared only in Authorization. No prompt or draft persistence was found.
Audits passed with `gpt-6.1-sol` and `gpt-5.4`; these are test model IDs, not live account-access checks.
The downloaded native archive matched the official release asset SHA-256:
`a0bf572d2f93f056c6712a6da348e96078dc84f3885fd7be67807ef389cb3978`.
Version 1.1.14 permits 0.166.0 on Linux only. Windows retains 0.160.1 and 0.163.0.
Windows 0.166.0 and macOS execution remain blocked pending native policy audits.

The three former identical containment messages now distinguish the initial project-directory
check, an invalid relative path, and the preparation-time project-directory check.
They give a recovery action and omit absolute paths and file contents.
Synthetic tests cover the reported OneDrive-style directory and source filename,
a wrong project base, sibling-prefix escape and Windows case semantics when run on Windows.
The user's actual IDE base path was not available. These tests do not establish the cause
of the October 29 report. No OneDrive or case-normalization workaround was added.

### Baseline and five additional rounds

The full local suite passed **186/186 scenario groups**, with zero optional skips:
34 core, 50 IDE boundary, 40 source archive guard and 62 release guard cases.
These groups contain multiple assertions; they are not 186 independent user sessions.
The suite covers real synthetic Git repositories and subprocesses, plus mock/proxy IDE objects.
It includes partial-selection refusal, index preservation, literal paths, native executable
and model discovery failures, malformed/empty responses, elapsed subprocess timeout,
cancellation, sensitive/binary/large files, encoding bounds and symbolic links.

After the fixes, a separate ApplicationStarter ran in actual PyCharm 2026.2.4 APIs.
Each run used fresh config, system, plugins, log and home directories and a disposable Git project.
Commit selections were proxies; commit messages were actual IDE Documents.
The backend was deterministic and account-free. The test-only extension was added to a
sandbox copy of the JAR and is absent from the distribution.

| Pass | Focus | Passed / completed | Failed |
| --- | --- | ---: | ---: |
| Baseline | Tracked modified/added/deleted/renamed files, mixed unversioned selection, draft validation, typed message, local commit/push | 13/13 | 0 |
| Additional round 1 | Spaces, Unicode, UTF-8 BOM, UTF-16LE/BE BOM and shared regressions | 9/9 | 0 |
| Additional round 2 | Boundaries, missing/duplicate/ignored/sensitive/large files and symbolic-link escape | 12/12 | 0 |
| Additional round 3 | Discovery failure/cancellation, backend error, synthetic timeout/protocol error and shared regressions | 9/9 | 0 |
| Additional round 4 | Reentrant starts, selection changes during discovery, in-flight disposal and shared regressions | 10/10 | 0 |
| Additional round 5 | Ten repeated disk-freshness checks and shared regressions | 14/14 | 0 |

This is **67/67 completed IDE-API scenario groups**, including **54/54** in the five
additional numbered rounds. The local push used a disposable bare remote. It did not
stage or send unselected files to a model. A fresh complete pass was run after the EDT fix.
Headless tasks run synchronously, so these checks do not establish native click concurrency.

The native supplemental harness used actual mouse events on a test button and real
asynchronous IDE background tasks in PyCharm 2026.2.4 with its bundled JBR and Xvfb.
Its selection was a proxy and its backend was synthetic. All **4/4 native scenario groups passed** after the fix.
The corrected native log has no CodexCommit `SlowOperations` error. It tested five extra clicks
while a worker ran, typed-message preservation, EDT disposal/cancellation and project closure.
The maintained native starter is `src/test/java/dev/codexcommit/ide/GuiConcurrencyStarter.java`.
Register it in a disposable plugin copy, with `IdeApiRounds` and their nested test classes.
Use fresh directories under `codexcommit.qa.root`, set `codexcommit.qa.git` to native Git,
and launch `codexcommit-qa-rounds` with the SDK boot classpath and expanded VM arguments.
Use the bundled JBR for the native run. Keep data sharing off in the disposable profile.
Trust only the synthetic project and dismiss its first-run tour before the mouse checks.
The test extension and classes must not enter the production ZIP.
This tests the service with native event timing; it does not test the production Commit toolbar
or a real provider. The results and remaining diagnostic warnings are recorded below.

### Invalid trials, warnings and limits

A first IDE harness launch lacked expansion of SDK VM-argument placeholders and did not start.
The next baseline had 12 passing groups and one invalid setup failure because the Git mapping
was not ready. The harness now waits for the mapping; corrected baselines passed 13/13.
Neither trial is included in the final denominators. An initial verifier used an older CLI
and lacked proxy configuration. A concurrent verifier trial lost temporary cache files.
The corrected verifier uses 1.411, the configured proxy and a separate cache without concurrent access.
These were setup failures, not compatibility passes. One compile attempt needed a checked-exception
handler for the new selection recheck; the corrected full build passed.

Headless startup logs contain bundled commercial-plugin dependency-loading errors.
Native startup also logged a JetBrains OS Integration daemon launch error, without a CodexCommit frame.
Those IDE diagnostics are unresolved; successful assertions do not establish that they are harmless.
The earlier intermittent Git-ignore shutdown error remains unresolved and was not reproduced
in the final numbered rounds. The initial native run's CodexCommit EDT diagnostic was a confirmed
plugin issue and led to the background metadata change.
The configuration checker retains the warning about `until-build`. The supported range stays bounded.
Official verifier layout diagnostics include missing optional layout entries in the SDK.
Verifier compatibility results are separate from these startup and layout warnings.

Authenticated live-provider requests, Windows 0.166.0, native macOS execution, the user's original
project, full native Commit-toolbar acceptance, dynamic unload/reload, UI accessibility/theme/scaling,
and closing a native project before explicitly cancelling an active worker remain untested.
The native test closes the project after disposing the active service.
No private research project, installed plugin, existing settings or credentials were changed.
No QA request transmitted private project contents. Writing review is not formal STE certification.

The final supported-API full suite, build, archive audit, plugin structure and configuration
checks passed. Official Plugin Verifier 1.411 reported **Compatible** against both
`PY-262.11879.98` and `PY-262.10968.92`. An intermediate verifier reported deprecated
`ReadAction.compute` usage; the final source uses the supported `computeBlocking` API.
The source allowlist accepted all 75 release source files. Gitleaks 8.30.1 found no leaks
in the allowlisted source snapshot or extracted JAR resources; the archive audit also
checked packaged class data and metadata. These scans do not prove the absence of every secret.
The final local ZIP SHA-256 is
`7304712dd2d462a5c6d8cf083f2567c231ae1781526f12c90ea83c9ddb9957f7`.
The GitHub release workflow rebuilds the exact committed source and publishes its own checksum.
Hosted CI and publication results are recorded separately after the source commit.
Marketplace upload is assigned to the parent task to prevent duplicate submissions.


## 1.1.13 - selected unversioned files - 23 October 2026

Selected eligible unversioned files now enter the patch as additions without staging.
Native Git checks exact untracked paths and repository ignore rules. IDE ignore checks,
sensitive-file exclusions, bounded text reads, project boundaries and freshness checks remain.
The selection limit counts tracked and unversioned files together. No selected file is silently omitted.

The final local Gradle check, build, structure and archive audits passed: 34 core,
46 IDE boundary, 40 source guard and 62 release guard cases, 182 passes in total.
Two optional Windows symbolic-link branches were skipped. The project configuration task
retained its existing warning about the bounded upper build; the range was not expanded.
Official Plugin Verifier 1.411 reported compatibility with PY-262.10968.92.
The local ZIP SHA-256 is 019dee0e12ad0e3075eb4e28e42dd33dd89f46725339e1b038b6d9a77471438a.
The release workflow builds the tested source again and supplies its own distribution checksum.

Two corrected isolated PyCharm API baseline runs passed 106 assertions. Five additional
focused rounds passed 50 assertions. These finite deterministic trials used synthetic content
and mock provider responses. See [the QA record](QA-UNVERSIONED.md) for exact denominators,
invalid harness attempts, reproduction steps, native GUI concurrency gaps and the unresolved
intermittent IDE coroutine error observed during one baseline JVM shutdown.
The installed plugin and research repositories were not changed. No real provider request was made.

## 1.1.12 - selected text preparation - 22 October 2026

A local reproduction found a BOM-marked UTF-16LE Git baseline for a Markdown file and a UTF-8 working copy.
The previous decoder treated the UTF-16 NUL bytes as binary and the service displayed an unrelated generic warning.
Version 1.1.12 strictly decodes UTF-8 and BOM-marked UTF-16LE/BE before checking decoded NUL characters.
It retains stored-byte preflight limits and checks decoded UTF-8 file and combined sizes before patch generation.
Malformed encodings, binary content, sensitive-content checks, the 512 KiB patch limit and the 520 KiB request limit remain enforced.
Preparation failures now distinguish file comparison, policy checks, executable discovery and model discovery.
Only typed fixed validation messages are displayed; native stderr and filesystem exception text remain private.
Checked unversioned files now stop preparation with an add-or-uncheck instruction rather than being silently omitted.
The plugin does not add files to Git. A new unversioned selection also invalidates a pending result.
Native executable discovery also covers npm's nested optional-package layout without invoking launchers.

Local SDK compilation and synthetic regression tests passed: 34 core cases and 45 IDE boundary cases, no failures.
Two optional symbolic-link checks were skipped because this Windows host did not permit creating test links.
The regression includes an actual synthetic UTF-16 Git baseline and UTF-8 working copy, strict malformed/binary rejection,
UTF-8 expansion and combined-size boundaries, and nested npm executable discovery.
The final 1.1.12 Gradle build, structure check and archive/metadata audit passed.
The source archive guard passed 39 cases. The release guard passed 62 cases. There were 180 passing cases overall and two optional skips.
No research content was sent to a model. The reproduction project, installed plugin and existing IDE settings were not changed.
Local model discovery succeeded with the existing supported native CLI. No real-account generation was used to reproduce this defect.

Official Plugin Verifier 1.411 reported compatibility with PY-262.10968.92 for the final Gradle ZIP.
The project configuration check retained the existing upper-build warning. The bounded compatibility range remains unchanged.
Native Codex CLI 0.163.0 passed the loopback audit with model ID gpt-6.1-sol, fake authentication and a hostile synthetic diff.
The request exposed no tools, unrelated content or credentials; the synthetic draft returned without prompt/draft persistence.
The final local Gradle ZIP SHA-256 is 287515bd30c487f81e7d30a79a3c65c42c29b253c2776d2917ffc6028cb47a01.
The release workflow rebuilds the exact source on Linux; its distribution checksum is recorded with that release.
Hosted CI and publication results are recorded separately after the source commit.
Fresh isolated native IDE interaction was not tested: this execution session exposes no native app control.
The synthetic selection, stale-state, cancellation, process and animation regressions passed; they do not replace native GUI acceptance.
No new platform, account type, CLI version or compatibility range is claimed by this fix.


## 1.1.11 — Marketplace presentation — 20 October 2026

The public 1.1.10 description lost its inline PNG and custom HTML IDs during Marketplace sanitization.
Its remaining image had no `src`. The previous ID-based IDE renderer could not replace it.
Version 1.1.11 uses an immutable public HTTPS PNG and the same bundled static image.
The IDE also handles the exact cached 1.1.10 image tuple, only inside the verified CodexCommit panel.
Other image sources, changed links, missing data, and known other-plugin panels remain excluded.

The Overview has a short introduction, three steps, an image, setup requirements, and help links.
Short explicit lines avoid the native Details renderer's paragraph clipping.
Additional Info groups Documentation and Privacy above the native rows, with equal-width, left-aligned buttons.
Native links are retained. Existing Documentation or Privacy links suppress the matching fallback.
The canonical privacy notice now lives in this public repository and explains public image requests.
No source selection, Codex model, process, or commit-message behavior changed.

| Check | Result |
| --- | --- |
| Core regression cases | 33 passed, 0 failed, 0 skipped |
| IDE boundary cases | 43 passed, 0 failed, 0 skipped |
| Source archive guard | 39 passed, 0 failed |
| Plugin archive and metadata guard | 62 passed, 0 failed |
| Total | 177 passed |
| Build and plugin structure | Passed |
| Official Plugin Verifier 1.410 | Compatible with `PY-262.10968.92`, offline |

The full check passed before a descriptor-only line-break correction.
After that correction, the package, all 101 archive/metadata guard cases, structure check, and official verifier passed again.
The Java classes and 76 core/IDE regression cases were unchanged by that correction.
The bounded `until-build` warning remains intentional. JUnit and searchable-options tasks remain disabled and are not passed tests.

Final local candidate SHA-256:

`24b31540da15df6c18161f29ce62d7413a0d8845613977dde4394ac6c83b221f`

The public pinned PNG returned HTTP 200 as `image/png`. Its 48,439 bytes exactly match the bundled 2200 × 464 image.
Its SHA-256 is `882418f2e776c524b141f661580b2e0d9f442d322d0ca7b265ed152eb0be1df2`.
Both Marketplace gallery PNGs are exact 3840 × 2160 frames from the existing native lossless sample capture.
They contain synthetic files and a local test draft, with no personal account or project data.
They were not upscaled or composited.

An isolated PyCharm 2026.2.3 profile loaded the exact final local ZIP at four times logical pixel density.
The native Details renderer used a Marketplace `PluginNode` model, not a replacement editor-pane text fixture.
It displayed the bundled descriptor, ID-stripped current HTTPS HTML, and the exact published 1.1.10 no-source HTML.
The picture remained readable at narrow, default, and wide sizes: 347 × 73, 404 × 85, and 666 × 140 logical pixels.
All three layouts had no horizontal clipping. Longer content used normal vertical scrolling.
Additional Info retained native Source Code and License rows. Documentation, Privacy, Version, and Plugin ID aligned at the same parent x position.
Repeated tabs kept one fallback panel. An explicitly synthetic native-Documentation metadata variant retained one native Documentation link and only the missing Privacy fallback.

An actual mouse click opened the bundled full-screen image; Esc closed it.
Switching to another plugin removed the owned panel and renderer. Returning and reopening Plugins retained one panel.
Dynamic unload with the viewer open passed the SDK validation and unload operation.
It closed the viewer, restored the editor kit, and removed the Overview and motion-policy listeners.
All owned UI processes stopped. The native checks made no account or model requests.

Gitleaks 8.30.1 found no secrets in the approved source snapshot, unpacked package metadata, or extracted class constants.
The archive audit also checked every packaged entry against its resource allowlist and secret patterns.
These checks do not prove zero risk or complete real-account acceptance.

Marketplace submission, gallery uploads, URL-field edits, and approval remain separate from local verification.
The release workflow independently builds and verifies its exact Git commit and records its artifact hash.
Native Windows behavior, macOS execution, real Codex account responses, and future IDE versions are outside this presentation check.

## 1.1.10 — public support contact and privacy notice

The publisher remains `nvxraM`. The approved public contact is now `nvxram.support@gmail.com`.
Both the plugin Overview and Additional Info link to the public profile-repository privacy notice.
An unauthenticated HTTP read confirmed that the page is accessible and contains the new support email.
The source repository remains private. The license, account ownership and CLI integration are unchanged.
Marketplace submission remains paused; this update does not claim submission or approval.

The local build, structure check and 147 regression/archive cases passed (33 core, 35 IDE boundary,
36 source guard, 43 release guard). Plugin Verifier 1.410 reports Compatible against `PY-262.10968.92`.
The existing bounded-build configuration warning remains intentional.
Packaged-byte inspection confirmed version 1.1.10, the unchanged publisher name, the new support email,
and the new URL in both the descriptor and compiled Additional Info code. The old email and private privacy URL
are absent from the packaged JAR. This is a byte-level check, not a native GUI interaction test.
Local candidate SHA-256: `70c35809ecbe2ccf5f83edb508608751340a1de3cd9c4b11f6555cfc2d6953ec`. The release workflow records its independently built artifact hash.
Native GUI acceptance, native Windows Codex execution and real-account responses remain untested.


## Publisher metadata and GitHub release preparation — 18 October 2026

The unpublished 1.1.9 candidate now uses the approved publisher `nvxraM` and the public contact approved for that version.
The privacy notice retains its data-processing disclosure and links to its repository-hosted page.
The repository is private and has no GitHub Pages site. That URL is not yet a publicly readable Marketplace privacy page.
Marketplace submission and approval are separate; neither is claimed here.

The runtime CLI integration is unchanged from the compatibility check below.
The source archive guard now includes the manual GitHub release workflow. Local checks pass 147 cases:
33 core, 35 IDE boundary, 36 source guard and 43 release guard cases. Build and structure checks pass.
Plugin Verifier 1.410 reports Compatible for this updated ZIP against `PY-262.10968.92`, offline.
The metadata-updated local ZIP has SHA-256 `22c59e2cec258d8583de5b1b958c714bed08d2d81eabf6ff9dfa7e3e6ba27bdf`.
The release workflow independently builds, tests and verifies its exact source commit, and records its own ZIP hash.
The local ZIP hash does not substitute for the hash of an independently built release artifact.

The workflow passed actionlint 1.7.12 and shell/Python syntax checks. Actual local validation scripts rejected
version mismatch, shell text, symbolic refs and missing commits. Mocked API tests rejected existing releases/tags,
authentication/server failures and artifact tampering. These mocked checks are not successful publication evidence.
The workflow uses read-only build permissions and grants `contents: write` only to its separate release job.
No PAT, persistent credential or repository permission setting was added or changed.

## Compatibility check — 18 October 2026

Repository: https://github.com/nvxraM/CodexCommit.
Base revision: `6e39dbe7e356c772be313bd3200a6466b479547b`.
Candidate: source version 1.1.9. The checked 1.1.8 release ZIP is unchanged.

Official stable releases checked today:

- [PyCharm 2026.2.3](https://www.jetbrains.com/pycharm/download/), build `PY-262.10968.92`, released 18 September 2026.
- [Codex CLI 0.163.0](https://github.com/openai/codex/releases/tag/rust-v0.163.0), released 15 October 2026.

The original code rejects 0.163.0 before generation and automatic model selection.
The candidate accepts exactly 0.160.1 and 0.163.0. Unknown versions and prereleases remain blocked.
The IDE range remains `262.10968.92` through `262.*`. Older IDEs and the 263 EAP are not claimed.

Linux x86-64 checks used OpenJDK 25+36, Gradle 9.1.0, IntelliJ Platform Gradle plugin 2.19.0,
and Plugin Verifier 1.410. The native Linux musl CLI archives matched GitHub release asset SHA-256 metadata.

| Check | Result | Scope |
| --- | --- | --- |
| `check buildPlugin verifyPluginStructure verifyPluginProjectConfiguration` | Pass | 33 core, 35 IDE boundary, 35 source guard, 43 release guard cases: 146 total |
| Official Plugin Verifier | Compatible | Exact candidate against `PY-262.10968.92`, offline |
| `auditCli` with 0.160.1 and 0.163.0 | Pass | Real native CLI, fake key, loopback response server, synthetic diff; model ID `gpt-5.4` |
| 0.163.0 audit with `gpt-6.1` | Pass | Same loopback test with another model ID; no claim of real model availability |
| Tagged 0.163.0 source review | No required profile change found | ModelInfo schema, tool registration, configuration schema, official provider defaults |

The native CLI tests verify automatic model discovery, exact large-prompt delivery, empty tools,
synthetic draft return, excluded file/configuration/skill/environment/home markers, fake-key header placement,
and no prompt/draft/fake-key persistence. They do not call OpenAI or test model behavior.
The IDE boundary suite uses SDK classes and synthetic local Git fixtures. It does not click the IDE toolbar.
JUnit and searchable-options tasks are disabled and are not counted as passing tests.

The first ordinary Gradle run failed the descendant-termination assertion because this container's PID 1
leaves killed children as zombies. The unchanged assertion passed with Gradle under an owned Linux child subreaper.
The Gradle verifier task could not create its default read-only home cache. Direct invocation with a writable
`-Duser.home` passed. The verifier reported missing optional SDK layout modules, with no plugin compatibility finding.
The configuration task warns about `until-build`; the bounded range is retained deliberately.

Commands, from `plugin/` (set `JAVA_HOME` to JDK 25 and use a writable `GRADLE_USER_HOME`):

```sh
sh gradlew check buildPlugin verifyPluginStructure verifyPluginProjectConfiguration --no-daemon
sh gradlew auditCli -PcodexExecutable=/absolute/path/to/native/codex --no-daemon
sh gradlew auditCli -PcodexExecutable=/absolute/path/to/native/codex -PauditModel=gpt-6.1 --no-daemon
java -Duser.home=/writable/verifier-home -jar /path/to/verifier-cli-1.410-all.jar check-plugin build/distributions/CodexCommit-1.1.9.zip /path/to/pycharm-2026.2.3 -offline -verification-reports-dir /writable/reports
```

Candidate ZIP SHA-256: `aec10dc074f217c1fd6e7794014290ce97bec2b1de9f3df0b77ea13cbdb2a222`.

No display server was available for a fresh native UI acceptance run. Real account authentication, real model responses,
Windows execution of CLI 0.163.0, native UI generation/cancellation/unload, and future IDE builds remain untested in this run.
macOS execution remains disabled. No credentials, installed plugin, release ZIP, or schedule were changed.
See [the repeat check procedure](BUILD.md#repeat-compatibility-check). Build/verifier success alone is not an end-to-end guarantee.

## Earlier verification records

Date: 17 October 2026.
Version: 1.1.8.

This record separates software tests from language review.
It does not prove that the plugin has no risk.

## Current candidate

Version 1.1.8 uses the approved outer-cube turn, corner tilt, acceleration, and return.
The inner cubes keep their opposite X rotations and 3.2-second period during generation.
The busy outer curve repeats every 9.6 seconds. Completion uses a 720 millisecond return curve.
Painting and timer callbacks follow EDT scheduling.
Draft insertion and the job's busy state do not wait for that visual return.
A new request during the return joins the next busy curve without a pose jump.

The toolbar draws local Java2D vector paths at the display scale. It bundles no loading-frame files or browser code.
The coalesced 40 millisecond timer stops when hidden, disposed, or motion is disabled.
Power save and screen reader modes use the static home pose. The policy listener is removed on disposal.
The renderer caches projected paths for unchanged poses and reuses its bounded 216-face storage.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 32 | 0 | 0 |
| Git, selection, screenshot, and motion boundaries | 35 | 0 | 0 |
| Source archive guard | 35 | 0 | 0 |
| Plugin archive and metadata guard | 43 | 0 | 0 |
| Total | 145 | 0 | 0 |

The Linux Gradle check, build, structure check, and project configuration check passed.
Plugin Verifier 1.410 reports Compatible with `PY-262.10968.92`, offline.
The existing supported-build warning remains. Future IDE versions have no acceptance result.
Disabled JUnit and searchable settings tasks are not counted as passed tests.
The standalone IDE checks also passed at the default and explicit twice-sized user scales.
The first Windows CI run found missing SDK display-scale initialization in the standalone test harness.
The harness now precomputes the SDK's system-scale and font data from UI defaults before the tests.
It retains the detected DPI and user scale. The production code and checked installable ZIP are unchanged.
The offline helper passed all 67 core and IDE checks and audited its separate package.
An initial offline run hit the descendant-liveness assertion in this container, whose PID 1 does not reap children.
A controlled probe confirmed that a killed zombie reports alive until reaped.
The exact POSIX build entrypoint then passed under an owned subreaper, with the assertions and production code unchanged.
The bundled-JBR and full-JDK helper builds produced identical ZIPs.

Native checks loaded the exact checked ZIP in an isolated PyCharm 2026.2.3 profile at four-times pixel density.
A real toolbar click produced the short sample draft with no dialogs.
The full 9.6-second outer curve and unchanged opposing inner rotations were observed.
Draft insertion occurred 20.7–146.7 milliseconds after the sample backend returned in the recorded runs.
These measurements describe a local test backend, not real model response time or a performance guarantee.

A quiet 20 millisecond observer bracketed the timer's finish between 703.8 and 724.2 milliseconds.
Under 4K capture load, the observed interval was 659.7–768.7 milliseconds.
These samples bracket the transition; they do not prove an exact timer stop by 720 milliseconds.
The return pose clamps to home at the configured duration. A repeat request resumed without an idle gap.
Cancellation, hide/show, power save, and screen reader stop/resume passed.
The static Overview resized correctly. Its four help links stayed scoped to CodexCommit.
A real click opened the full-screen picture; Esc closed it.
SDK removal during active generation with the viewer open stopped the timer, closed the viewer, and removed both listeners.
All owned GUI processes stopped after testing. No real account request was made.

Independent source review found no actionable defect in the motion, lifecycle, or archive changes.
The packaged JAR has no loading frames, JavaScript, machine paths, or screenshot harness markers.
Gitleaks 8.30.1 found no leaks in the unpacked plugin JAR, with full redaction.
The source snapshot uses 68 approved files. The reviewed source and reachable Git history also passed the secret scan.
Reachable commit identities use GitHub no-reply addresses.

Both README wordmarks render at 2400 × 768 pixels, without upscaling.
Their lossless, transparent WebP loops last exactly 12 seconds. The original outlined text pixels stay unchanged.
Decoded keyframes match the rendered source. The first and last visible home frames match.
Only the two named wordmark WebPs receive an 8 MiB source-file limit.
The usage demo retains its 24 MiB limit. Other source files retain the 2 MiB limit.

New native lossless WebP captures show sample files and the exact candidate:

- Usage demo: 3840 × 2160 pixels, 544,342 bytes, 17.893 seconds, with a 2.768-second final draft pause.
- Button example: 2200 × 464 pixels, 768,136 bytes, 17.800 seconds, with a 2.640-second final pause.

No capture was upscaled. The original static button PNG remains unchanged in the Overview and bundled viewer.

Real account responses, native IDE updates during generation, and classloader garbage collection remain untested.
These results do not certify zero risk or formal STE conformity.

The checked Gradle ZIP has SHA-256:

`d03066ac4020ca449f45694b3c270fed4ad0119da185b46fb3940c02860e9939`

## Previous 1.1.7 candidate

Version 1.1.7 uses the supplied cube artwork in the plugin, toolbar, README, and new screenshots.
Static icons and wordmarks are SVGs. The toolbar uses 40 local vector frames at 16 logical pixels.
Only the active toolbar button and the GitHub usage demo animate. The Overview picture stays static.
The source frame geometry and colours match the supplied pack. Only logical width and height change.
All 245 supplied checksum entries matched. Static SVGs contain no scripts, external links, or active animation nodes.
The original font notice is retained with the outlined wordmarks.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 32 | 0 | 0 |
| Git, selection, screenshot, and animation boundaries | 33 | 0 | 0 |
| Source archive guard | 33 | 0 | 0 |
| Plugin archive and metadata guard | 44 | 0 | 0 |
| Total | 142 | 0 | 0 |

The Linux Gradle check, build, structure check, and project configuration check passed.
The official Plugin Verifier 1.410 reports Compatible with `PY-262.10968.92`, offline.
The offline helper compiled the same source, passed all 65 core and IDE tests, and audited its package.
The existing supported-build warning remains. Future IDE versions have no acceptance result.
The disabled ordinary JUnit and searchable settings tasks are not counted as passed tests.

Native checks used an isolated PyCharm 2026.2.3 profile, synthetic files, and a local test backend.
The exact final ZIP loaded with the normal default motion settings.
A real mouse click selected three tracked files and started generation. The disabled icon stayed coloured and animated.
The draft contained a short subject and two bullets. No request or draft dialog opened. Completion stopped the timer.
Cancellation stopped it too. Hiding the Commit window stopped it; showing the window restored it during the same job.
Power save and screen reader modes kept the logo static.
Turning either mode off resumed the same active job without a forced repaint or a direct helper refresh.

The exact final ZIP also passed responsive Overview checks: 351 × 74 narrow, 409 × 86 default, and 670 × 141 wide.
All four Additional Info links appeared. Another plugin retained its native renderer and had no owned links.
Returning to CodexCommit restored the links. A real mouse click opened the full-screen viewer; Esc closed it.
SDK removal passed with both generation and the viewer active. It stopped the timer, closed the viewer,
removed the Overview observer and screen reader listener, and restored the original editor kit.
Both owned listener counts changed from one to zero.

Native testing caught an incorrect tool-window animation preference gate and two policy-resume gaps before release.
The final code uses the actual screen reader change event and normal busy-action updates for power save.
The new public-API regression tests screen reader stop, resume, and cleanup.
The coalesced 80 ms timer does no idle polling. Disposal removes the owned policy listener.

The new captures use native four-times pixel density, without upscaling:

- Button and tooltip: 2200 × 464 PNG.
- Sample draft: 1824 × 1412 PNG.
- Usage demo: 3840 × 2160 lossless WebP, 229,364 bytes, 10.001 seconds.

The demo contains 30 optimized frames and 15 distinct toolbar states. Its final draft pause lasts 2.001 seconds.
The Overview embeds the exact static button PNG and bundles the same bytes for its full-screen viewer.
Archive guards require all 40 approved frames and compare packaged SVG and PNG bytes with source.
Only the named usage demo gets a 24 MiB source-file limit. Other source files retain the 2 MiB limit.

Native Markdown preview created one empty JCEF directory in the cached SDK.
All 12,567 SDK regular files matched the original archive by SHA-256.
The empty generated directory was removed after shutdown. The final Gradle check passed with cache integrity restored.
Later native checks use a separate runtime SDK copy.

The source snapshot contains 104 approved files and byte-matches the reviewed tree.
Gitleaks 8.30.1 found no leaks in that snapshot, the unpacked final plugin JAR, or reachable Git history.

These checks do not test real account responses or prove classloader garbage collection.
They do not certify zero risk or formal STE conformity.

The final ZIP has SHA-256:

`ab104a32a755e9b296d9534ff14336844b6d40c2c565a87943c7dcc407693b56`

## Initial 1.1.7 UI candidate (superseded)

Version 1.1.7 uses three short Overview bullets and a responsive button picture.
Clicking the preview opens the bundled picture in an owned, full-screen window. Esc closes it.
Additional Info links to GitHub, the user guide, the MIT license, and privacy information.
The image bytes are the original GitHub screenshot.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 32 | 0 | 0 |
| Git, selection, and screenshot boundaries | 28 | 0 | 0 |
| Source archive guard | 25 | 0 | 0 |
| Plugin archive and metadata guard | 39 | 0 | 0 |
| Total | 124 | 0 | 0 |

The Linux Gradle check, build, structure check, and project configuration check passed.
The official Plugin Verifier 1.410 reports Compatible with `PY-262.10968.92`, offline.
The existing supported-build warning remains. Future IDE versions have no acceptance result.
The ordinary JUnit and searchable settings tasks remain disabled and are not counted as passed tests.

Five new headless screenshot checks cover landscape and portrait fits, invalid dimensions, actual grow/shrink painting,
and PNG decoding with exact pixel checks and malformed input rejection.
Native testing found a double-close error in the first candidate's image loader. The final decoder uses an explicit image reader.
The decoder regression now exercises that code path.
The bundle includes the PNG for the viewer. The release audit compares it to the original documentation image.

An isolated PyCharm 2026.2.3 profile loaded the exact final candidate through its normal startup listeners.
The preview measured 407 × 86 at the default width, 669 × 141 when wide, and 350 × 74 when narrow.
A real mouse click opened the native full-screen viewer. A real Esc key closed it and preserved the Plugins dialog.
Additional Info showed four help links. Another installed plugin showed no owned links and retained the SDK renderer.
Returning directly to CodexCommit's Additional Info restored the four links. Returning to Overview restored the responsive preview.
No test UrlOpener or browser preference override was active in these final checks.

The SDK accepted dynamic removal while the full-screen viewer was open.
Removal closed the viewer, restored the SDK editor kit, removed all four help links and preview components,
and left zero owned AWT observers. This check does not cover active Codex generation or prove classloader garbage collection.

The offline helper also compiled the project, passed its 60 core and IDE tests, and audited its package.
The source archive contains 57 approved files.
Gitleaks 8.30.1 found no leaks in the reviewed source snapshot, unpacked plugin JAR, or reachable history.
Real account responses and active-generation unload remain outside this release's UI checks.

The final ZIP has SHA-256:

`86eb99fba76da345f292e7c3deda63e89c0eb83f92b88cfb7eacaf065addde26`

## Previous 1.1.6 candidate

Version 1.1.6 adds the existing button screenshot to the plugin Overview.
The descriptor embeds the original PNG bytes. The image needs no image-host request or GitHub login.
What's New contains the current version and two short bullets.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 32 | 0 | 0 |
| Git, patch, path, and selection boundaries | 23 | 0 | 0 |
| Source archive guard | 25 | 0 | 0 |
| Plugin archive and metadata guard | 39 | 0 | 0 |
| Total | 119 | 0 | 0 |

The Linux Gradle check, build, structure check, and project configuration check passed.
The official Plugin Verifier 1.410 reports Compatible with `PY-262.10968.92` for the final ZIP, offline.
The supported-build warning remains. Future IDE versions have no acceptance result.
The ordinary JUnit and searchable settings tasks remain disabled and are not counted as passed tests.
The offline helper compiled the project, passed its 55 core and IDE/Git checks, and audited its package.
Both version-file readers rejected linked, oversized, and FIFO metadata in six additional manual fixture checks.

Release checks reject stale source or packaged versions, stale or excessive release notes, and missing or changed inline images.
Each version must have one to three current bullets within 60 words. The full history stays in `CHANGELOG.md`.
Package filenames now use `pluginVersion` from `gradle.properties`.
All production classes, icons, and license bytes match 1.1.5. Only the descriptor and build manifest differ in the JAR.
Real account responses and active-request unload remain untested.

An isolated PyCharm 2026.2.3 profile loaded the final ZIP.
The Overview image and all text fit the default Plugins pane without horizontal or vertical scrolling.
The original 1100 × 232 image renders at 400 × 84. Its decoded bytes match the GitHub screenshot.
The native What's New tab shows the current heading and two brief bullets.
These display checks used a temporary profile and no real account.
Gitleaks 8.30.1 found no leaks in the reviewed source snapshot, unpacked plugin JAR, or reachable history.

The final ZIP has SHA-256:

`f2a6cdccc0ac4d5cda3f9e3f6d69db95d3203567fc1e32a080f71d60df092c64`

## Repository layout — 3ace223, 17 October 2026

The repository root has five entries: `.github`, `.gitignore`, `LICENSE`, `README.md`, and `plugin/`.
The project, guides, build tools, and release copies are under `plugin/`.
GitHub reads the security policy from `.github/SECURITY.md`.

The Linux Gradle check, plugin build, structure check, and project configuration check passed from `plugin/`.
All 89 local checks passed: 32 core, 23 IDE/Git, 25 source archive, and 9 plugin archive checks.
The offline helper also compiled the project and passed its 55 core and IDE/Git checks.
The rebuilt Gradle ZIP is byte-identical to the released 1.1.5 ZIP identified below.
Production source, license text, screenshots, and the released ZIP are unchanged.

## Previous 1.1.5 candidate

Version 1.1.5 accepts selected `.idea/workspace.xml` as workspace metadata.
The file stays checked for the user's Git commit. Generation never reads its XML body or Git baseline.
It does not capture unsaved workspace text, hash workspace content, or count it toward the source byte budget.
A mixed selection sends the source patch and one fixed generic note about workspace changes.
A workspace-only selection uses a fixed local draft without Codex, model detection, or account calls.
Workspace autosaves do not invalidate a source draft. Source and message freshness checks remain active.
Other sensitive paths, partial selections, links, invalid locations, and source/workspace renames remain blocked.
The README keeps the user's short installation prompt and repository link.

The Linux Gradle check, plugin build, plugin structure check, and project configuration check passed.
The supported-build warning remains. Future IDE versions have no acceptance result.
The checked ZIP has SHA-256:

`9d2f774ab6d05925c2e5c74d29070cec064f51f61d5f32550878bc1381a2fc29`

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 32 | 0 | 0 |
| Git, patch, path, and selection boundaries | 23 | 0 | 0 |
| Source archive guard | 20 | 0 | 0 |
| Plugin archive guard | 9 | 0 | 0 |
| Total | 84 | 0 | 0 |

The regressions cover the fixed prompt note, safe nested workspace paths, sensitive ancestors,
workspace status and rename boundaries, autosaves, atomic replacement, malformed and oversized omitted content,
missing files, directories, project escapes, and symbolic links.
The ordinary JUnit and searchable settings tasks remain disabled by design.
They are not counted as passed tests.
The official Plugin Verifier 1.410 reports Compatible with `PY-262.10968.92`, offline with no dependency downloads.
The native Codex CLI 0.160.1 loopback audit passed for `gpt-5.4` with the current prompt.
It used synthetic data and a fake credential. The tool array was empty. A real account remains untested.
The current button and draft screenshots remain accurate and retain twice the original pixel density.

### Native workspace checks

An isolated PyCharm 2026.2.3 profile loaded the exact candidate JAR from the checked ZIP.
These tests used real project Git changes and a controlled Commit selection.
A test backend supplied the model and draft. No real account or external model request was used.

| Check | Result |
| --- | --- |
| Workspace-only with a nonexistent Codex path | Applied the fixed local draft. No model detection or generation call. |
| Source plus root and nested workspace files | Sent the exact source diff and fixed note. Workspace paths and canaries were absent. |
| Open unsaved workspace document | Its contents stayed outside the prompt. |
| Workspace autosave and atomic file replacement | Accepted the source draft and preserved the checked selection. |
| Source edit during generation | Refused the stale draft. |
| Message typed during generation | Preserved the typed message. |

The four grouped checks took 406–599 milliseconds with the supplied backend and control polling.
These times do not measure a real model response or guarantee performance.
Each recorded final state had no visible dialog. A later deliberate document/disk conflict opened an IDE-owned cache dialog.
This does not prove that PyCharm never opens its own dialogs.
The candidate toolbar invocation was not completed; the earlier 1.1.4 action result below remains historical.
Gitleaks 8.30.1 found no leaks in the reviewed source snapshot, release directory, or reachable history, with full redaction.

Read the [hosted workflow results](https://github.com/nvxraM/CodexCommit/actions/workflows/check.yml) for each exact commit.
The Ubuntu, Windows, and macOS jobs test source boundaries without account credentials.
They do not prove native macOS generation support; macOS execution remains blocked.
The first 1.1.5 run passed Ubuntu and macOS. Windows exceeded its 30-minute job limit.
GitHub did not provide an archived Windows build log. No specific Gradle task failure could be established.
The workflow now caches Gradle dependencies and allows 45 minutes for a cold build.

## Previous 1.1.4 candidate

Version 1.1.4 names an excluded file and tells the user to uncheck it in the Commit window.
The warning identifies IDE settings files. The filename exclusions remain unchanged.
One button click prepares and sends the request in background tasks.
The draft appears directly in the commit message field. No request or draft dialog opens.
The prompt requests a subject of at most 50 characters and 1–3 bullet points.
It requests at most 12 words per bullet and 50 words for the complete message.
The README gives Codex setup help first and manual installation last.
Connecting the repository to Codex does not install the plugin in local PyCharm.

The Linux Gradle check, plugin build, plugin structure check, and project configuration check passed.
The supported-build warning remains. Future IDE versions have no acceptance result.
The checked ZIP has SHA-256:

`ee49d82a91fc5dd0510cf4c8dbe6f3eb22cba6074994c8b9c62a0b3d0935ca53`

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 31 | 0 | 0 |
| Git, patch, path, and selection boundaries | 18 | 0 | 0 |
| Source archive guard | 20 | 0 | 0 |
| Plugin archive guard | 9 | 0 | 0 |
| Total | 78 | 0 | 0 |

The new regressions cover `.idea/workspace.xml`, nested IDE settings, credential filenames,
ordinary Python source, escaped markup, direction controls, bounded notices, and absolute-path refusal.
The ordinary JUnit and searchable settings tasks remain disabled by design.
They are not counted as passed tests.
The native file and CLI checks under the 1.1.3 heading are historical results.
A real account and model response remain untested.

### Native one-click checks

An isolated PyCharm 2026.2.3 profile loaded the exact checked JAR.
A test backend supplied a sample model and draft. No real account or external model request was used.
The actual action, project service, background tasks, Git reads, freshness checks, and message field ran in the IDE.

| Check | Result |
| --- | --- |
| One button click | Filled the commit message field. No dialogs opened. |
| Repeated start during generation | Started one generation only. |
| Message typed during generation | Preserved the typed message. |
| Background task cancellation | Left the message unchanged. |
| Same-size source change with restored timestamp | Refused the stale result. |
| Backend failure | Left the message unchanged. |
| New request after these cases | Filled the message field successfully. |

Both README images were captured at twice the original pixel density from this isolated IDE.
They show the button and the short draft in the message field. They use sample data.
The final ZIP contains no review-dialog class.
The native Codex CLI 0.160.1 loopback audit also passed with `gpt-5.4` and the current prompt.
It used a fake test credential, local server, and synthetic patch. It exposed no tools.
This does not establish real-model output length or real-account generation.

### Hosted checks

The previous main revision, `7c7caab`, passed the Ubuntu, Windows, and macOS jobs.
It includes the symbolic-link cleanup fix. The older failed run used `fc06eec`.
This update pins `actions/upload-artifact` 7.0.2, which uses Node.js 24.
Read the [workflow results](https://github.com/nvxraM/CodexCommit/actions/workflows/check.yml) for each exact commit.

## Previous 1.1.3 candidate

Version 1.1.3 accepts up to 500 tracked files and 50 MiB of combined before and after text.
The patch limit is 512 KiB. The complete request limit is 520 KiB.
The draft limit remains 16 KiB and 100 lines.
The plugin detects the saved local Codex CLI model or uses the CLI default.
It prepares files and verifies content in background tasks with progress and cancellation.

The Linux Gradle check, plugin build, plugin structure check, and project configuration check passed.
The supported-build warning remains. Future IDE versions have no acceptance result.
The checked ZIP has SHA-256:

`a401503b0a5e0d5550fa223ff2e1735c5010c93c82b1b50e869be80d130b7fdc`

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 31 | 0 | 0 |
| Git, patch, path, and selection boundaries | 15 | 0 | 0 |
| Source archive guard | 20 | 0 | 0 |
| Plugin archive guard | 9 | 0 | 0 |
| Total | 75 | 0 | 0 |

The ordinary JUnit and searchable settings tasks remain disabled by design.
They are not counted as passed tests.
The tests cover exact UTF-8 byte caps, oversized historical files, streamed hashes, cancellation,
model response bounds, invalid model IDs, default selection, and malformed local protocol replies.

### Native file and UI checks

An isolated PyCharm 2026.2.3 profile loaded the candidate on Linux.
These checks used tracked synthetic files and the actual snapshot and patch code.

| Check | Result |
| --- | --- |
| 500 selected files | Patch of 76,280 bytes and both freshness checks passed. |
| 501 selected files | Rejected at selection capture. |
| 25 MiB baseline plus 25 MiB current file | Exact 50 MiB budget passed. Patch of 8,313 bytes passed. |
| 50 MiB plus additional selected content | Rejected before file body preparation. |
| Same-size content change with the original timestamp restored | Background hash verification rejected the old snapshot. |
| Commit message edited after capture | UI freshness verification rejected the old snapshot. |

The 500-file preparation took about 6.3 seconds in this isolated cloud session.
Selection capture took about 6 milliseconds. An EDT test event returned in about 0.15 seconds during preparation.
The exact 50 MiB preparation took about 1.2 seconds. Capture took less than 1 millisecond.
These observations are not performance guarantees for other computers or storage.

The cloud host has system Codex configuration. The existing managed-configuration guard blocked full generation on this host.
No real account or external model request was used. Native real-account generation and active-job unload remain untested.

### Native model and request checks

Native Codex CLI 0.160.1 passed local loopback audits for `gpt-5.4` and `gpt-5.3-codex`.
Each audit detected the saved CLI model and sent a synthetic patch larger than 400 KiB to a local test server.
The received user text matched the reviewed prompt exactly. No truncation occurred.
The request used the detected model and an empty tool array.
Unselected file, instruction, configuration, environment, home-path, and authentication markers were absent from the model body.
The fake test credential appeared only in its expected authentication header.
CLI default model discovery also passed with an isolated local catalog.
These checks do not establish access to every model or test a real model response.

The large request test found an old 256 KiB diagnostic stream cap.
Native CLI prompt echo exceeded that cap. The new cap follows the bounded request size.
Diagnostic text remains discarded. The oversized-output, timeout, and cancellation tests still pass.

### Documentation images

The three examples were recaptured at twice the original pixel density.
Each review image appears below its instruction and links to the full image.
Both review dialogs use supplied sample text. Read [screenshot details](images/README.md).

## Previous 1.1.2 candidate

The 1.1.2 candidate uses CodexCommit for the plugin, packages, UI, and download.
It retains the 1.1.1 fix for whole-file selection when an editor tab is closed.
It retains the coloured icon and ASD-STE100 prompt rules.
Its SHA-256 is:

`5994416a3d81ba73f275d3d35d004d7fe80ea434ceca62fec3384c0f28f49d7c`

The full Gradle check, plugin build, and plugin structure check passed on Linux.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 24 | 0 | 0 |
| Git, patch, path, and selection boundaries | 12 | 0 | 0 |
| Source archive guard | 20 | 0 | 0 |
| Plugin archive guard | 9 | 0 | 0 |
| Total | 65 | 0 | 0 |

The IDE boundary suite now includes the SDK classes in its runtime classpath.
The Linux fixture cleanup removes symbolic links without changing their DOS file attributes.
The regular JUnit task and searchable settings tasks remain disabled by design.
They are not counted as passed tests.

### Native selection checks

The previous candidate rejected a checked whole-file change when its editor was closed.
A native PyCharm 2026.2.3 test reproduced that failure.
The same isolated Linux profile then loaded the built 1.1.2 candidate.

| Check | Result |
| --- | --- |
| Checked file with no editor or line tracker | Capture, patch construction, freshness check, and request review passed. |
| Checked file with an open editor and line tracker | Capture, patch construction, freshness check, and request review passed. |
| One of two hunks excluded | Selection rejected. The notification gave the specific cause. No request was sent. |
| Excluded hunk, then editor closed | Tracker retained the exclusion. Selection remained rejected. |
| Cancel request review | The dialog closed. No model request was made. |

These checks used a tracked sample Python file with two separate changes.
A local observer recorded the real toolbar action and tracker state.
The test did not bypass selection checks or open the request dialog directly.
No real account or live model response was tested.
The broader acceptance limits below still apply.

The settings page displays CodexCommit. The plugin ID is unchanged.
The documentation screenshots now show the renamed plugin and use sample data. See [screenshot details](images/README.md).
The following Windows results describe the earlier 1.1.0 candidate.

## Test system

| Item | Version |
| --- | --- |
| Host | Windows, x86-64 |
| PyCharm | 2026.2.3, build PY-262.10968.92 |
| JDK | JetBrains Runtime 25.0.4 |
| Gradle wrapper | 9.1.0, with a distribution checksum |
| IntelliJ build plugin | 2.19.0 |
| Codex CLI | 0.160.1 |
| Official Plugin Verifier | 1.410 |

## Tests

The final Gradle check completed successfully.

| Suite | Passed | Failed | Skipped |
| --- | --- | --- | --- |
| Core and credential boundaries | 24 | 0 | 1 |
| Git, patch, and path boundaries | 8 | 0 | 1 |
| Source archive guard | 11 | 0 | 0 |
| Plugin archive guard | 9 | 0 | 0 |
| Total | 52 | 0 | 2 |

Windows did not permit the two symbolic link test branches.
The ordinary cleanup and file boundary tests passed.
The Gradle structure check and archive scan also passed.

The actual Codex CLI also passed a local request probe.
The probe used an empty temporary account directory and a false test key.
The model request contained an empty tools array.
It did not contain the user home path or the unrelated credential markers.
Only the expected false credential was present in the test authorization header.
The request did not include unselected files, user instructions, or unrelated account markers.
The temporary files did not contain the test prompt, draft, or false credential.
The probe did not use a real account or model service.

The actual PyCharm platform loaded and removed the plugin in a separate test profile.
The action, settings, and idle project service were created successfully.
The action and settings were absent after removal.
This result does not cover an open dialog, an active request, or classloader garbage collection.

The official Plugin Verifier reported compatibility with `PY-262.10968.92`.
It found no plugin compatibility or internal API problem.
It ran offline.

Gitleaks 8.30.1 found no secrets in the reviewed source snapshot.
The scan used full redaction and inspected archives to a depth of two.
The staged source and commit history will receive the same check before the push.

The earlier Windows-tested plugin ZIP contains one project JAR with 26 entries.
Its SHA-256 is:

`98e332fa2331dfea5bed480e1061051142419ce2aab95d0652ce1b963ea3c7e3`

The tests used false keys and temporary test accounts.
No real credential file was read by the audit.
The audit did not send private code or use a real model account.

## Repeat the checks

Set `CODEXCOMMIT_IDE_HOME` to the installed SDK path.
Use JDK 25 for the build.
From the repository root, enter `plugin/` before running the commands.

```powershell
cd plugin
.\gradlew.bat check buildPlugin verifyPluginStructure verifyPluginProjectConfiguration --no-daemon
.\tools\build-local.ps1 -IdeHome 'PATH_TO_YOUR_IDE'
java tools/SourceArchive.java --self-test
java tools/ReleaseAudit.java --self-test
java tools/ReleaseAudit.java build/distributions/CodexCommit-1.1.8.zip
```

The `check` task uses the `coreTest` and `ideBoundaryTest` programs.
It also checks the release archive and the archive guard rules.
There is no JUnit test suite.
The ordinary Gradle `test` task is disabled for this reason.
The searchable settings index tasks are also disabled.
These skipped tasks are not passed tests.

The official verifier uses the installed PyCharm SDK and offline mode.
The separate native lifecycle harness uses temporary IDE directories.
Its generated files are excluded from the public source.

## Compatibility limit

The supported build range starts at `262.10968.92` and ends at `262.*`.
The build tool recommends removal of the upper limit.
This project keeps the limit because a future platform has no verification result.
This is a recorded configuration warning.

## Language review

The description file and first README paragraph contain the same 50 words.
The Overview uses three short action bullets.
The README uses the project rules based on ASD-STE100.
The full official dictionary was not available for this review.
Formal STE conformity is not certified.

## Tests that remain incomplete

- A real account and real model response.
- Active generation during a native IDE update.
- Classloader garbage collection after removal.
- Complete native Linux generation with a real account. macOS execution remains blocked.
- Organization policies and managed accounts.

The existing HiClick repository and installed plugin are separate from this source project.
This work does not change the HiClick source, environment, or Git settings.
