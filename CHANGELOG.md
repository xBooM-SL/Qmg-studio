# Changelog

## 1.5 (first clean version)

- Paper look with glass themes, line icons, no emoji, and a bottom bar with Create, Preview, Save and Tools.
- Live preview on a phone: drag with one finger, pinch to zoom, choose the background colour or "Match video".
- Friendly loading animation (two turning rings) on the start page and while the preview loads.
- Root is checked in at most 500 ms; the app opens even if root is still being asked.
- Bootloop guard: after 3 failed boots the module turns itself off.
- "Restore original animation" removes the module so your phone's own animation comes back.
- In-app update page (full screen, "Install now" / "Skip") from the GitHub Releases of `xBooM-SL/Qmg-studio`.
- Simple version numbers: 1.5, 1.6 ... 1.9, 2.0 ... 9.9, then 10.0.0.
- Safer root commands (file names are cleaned, installs are all-or-nothing, a stuck root command times out) and the updater only accepts https downloads from this repository's releases.
- The signing key lives only in GitHub Secrets, not in the project.
- The release page and the in-app update page show the notes from `RELEASE_NOTES.txt`.
- The Explore / gallery feature and the test repository are removed.
