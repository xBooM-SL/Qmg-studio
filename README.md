<div align="center">

<h1>QMG Studio</h1>

<p><b>Make custom Samsung boot and shutdown animations<br>from any video or GIF, right on your phone.</b></p>

<p>
<a href="https://github.com/xBooM-SL/Qmg-studio/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/xBooM-SL/Qmg-studio?label=latest&color=3ddc97&style=for-the-badge"></a>
<a href="https://github.com/xBooM-SL/Qmg-studio/releases"><img alt="Downloads" src="https://img.shields.io/github/downloads/xBooM-SL/Qmg-studio/total?color=4fc3f7&style=for-the-badge"></a>
<a href="LICENSE"><img alt="License" src="https://img.shields.io/badge/license-MIT-a78bfa?style=for-the-badge"></a>
<img alt="Platform" src="https://img.shields.io/badge/Android-Samsung-3ddc97?style=for-the-badge">
</p>

<p>
<a href="https://github.com/xBooM-SL/Qmg-studio/releases/latest"><b>Download</b></a> &nbsp;|&nbsp;
<a href="https://github.com/xBooM-SL/Qmg-studio/issues">Report a problem</a> &nbsp;|&nbsp;
<a href="CHANGELOG.md">Changelog</a> &nbsp;|&nbsp;
<a href="docs/FORMAT.md">Format notes</a>
</p>

</div>

<br>

QMG Studio turns a video or GIF into Samsung's `.qmg` animation, the format used for the power-on and power-off
animations, and installs it as a KernelSU / Magisk module. The live preview is made by the real encoder, so you see
what your phone will play.

> [!NOTE]
> Nothing from Samsung is bundled. The encoder reads its table at run time from the `libQmageDecoder.so` already on
> your own phone.

<br>

## What you need

<table>
<tr>
<td width="50%" valign="top">

**Phone and root**<br>
A Samsung phone with root. Works with <b>KernelSU</b> and with <b>Magisk</b>.

</td>
<td width="50%" valign="top">

**If you use KernelSU**<br>
Also install a metamodule such as <code>meta-overlayfs</code>. Magisk users do not need this.

</td>
</tr>
</table>

<br>

## Install

<table>
<tr>
<td align="center" width="33%" valign="top"><h3>1</h3>Download the APK from the <a href="https://github.com/xBooM-SL/Qmg-studio/releases/latest">latest release</a>.</td>
<td align="center" width="33%" valign="top"><h3>2</h3>Open it and allow "Install unknown apps" when Android asks.</td>
<td align="center" width="33%" valign="top"><h3>3</h3>Open QMG Studio and allow root. Later updates come inside the app.</td>
</tr>
</table>

Only download APKs from this repository. See [SECURITY.md](SECURITY.md).

<br>

## How to use

<table>
<tr>
<th width="18%" align="left">Create</th>
<td>Pick a video or GIF and choose boot, shutdown or both.</td>
</tr>
<tr>
<th align="left">Edit</th>
<td>Move and zoom the video on the phone preview with one finger and a pinch. Set the background colour, trim, change
speed, add fade, brightness, contrast and text.</td>
</tr>
<tr>
<th align="left">Save</th>
<td>Build the animation, then install it with one tap or save the module <code>.zip</code>.</td>
</tr>
<tr>
<th align="left">Tools</th>
<td>Back up your stock animation, restore the original animation, reboot.</td>
</tr>
</table>

<br>

## Features

<table>
<tr>
<td width="50%" valign="top">

**Make**
- Video and GIF input, trim up to 60 s
- Speed, fade in and out
- Boot and shutdown made together
- Any Samsung screen size ("Match my phone")
- Quality presets, dithering, target file size

</td>
<td width="50%" valign="top">

**See and check**
- Live preview, drag and pinch to place the video
- Background colour or "Match video"
- Check against your phone's own Samsung decoder
- Open any `.qmg` to preview it or save as GIF

</td>
</tr>
<tr>
<td colspan="2" valign="top">

**Stay safe**
- Backup of your stock animations and a one-tap "Restore original animation"
- Bootloop guard: if the phone fails to boot 3 times in a row, the module turns itself off

</td>
</tr>
</table>

<br>

## If something goes wrong

<details>
<summary><b>The animation does not show</b></summary>
<br>
With KernelSU you need a metamodule (for example <code>meta-overlayfs</code>).
</details>

<details>
<summary><b>The phone does not boot</b></summary>
<br>
The bootloop guard turns the module off after 3 failed boots. You can also remove the folder
<code>/data/adb/modules/qmgstudio_anim</code> from recovery or safe mode.
</details>

<details>
<summary><b>Before you start</b></summary>
<br>
Back up your stock animation first (Tools tab).
</details>

<br>

## Status

The encoder is checked bit-exact against Samsung's own decoder library for several screen sizes. It is not tested on
every phone. The bootloop guard still needs more testing on real devices.

<br>

<div align="center">

[MIT License](LICENSE)

Made by xBooM in Sri Lanka, with help from Claude.

</div>
