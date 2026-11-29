# QMG Studio

Make custom Samsung boot and shutdown animations from any video or GIF, right on your phone.

[Download](https://github.com/xBooM-SL/Qmg-studio/releases/latest) ·
[Report a problem](https://github.com/xBooM-SL/Qmg-studio/issues) ·
[Changelog](CHANGELOG.md) ·
[Format notes](docs/FORMAT.md)

QMG Studio turns a video or GIF into Samsung's `.qmg` animation, the format used for the power-on and power-off
animations, and installs it as a KernelSU / Magisk module. The live preview is made by the real encoder, so you see
what your phone will play.

Nothing from Samsung is bundled. The encoder reads its table at run time from the `libQmageDecoder.so` already on your
own phone.

## What you need

- A Samsung phone with root (KernelSU or Magisk).
- With KernelSU, a metamodule such as meta-overlayfs.

## Install

1. Download the APK from the [latest release](https://github.com/xBooM-SL/Qmg-studio/releases/latest).
2. Open it and allow "Install unknown apps" when Android asks.
3. Open QMG Studio and allow root in your root manager. Later updates come inside the app ("Install now" / "Skip").

Only download APKs from this repository. See [SECURITY.md](SECURITY.md).

## How to use

1. **Create**: pick a video or GIF and choose boot, shutdown or both.
2. **Edit**: move and zoom the video on the phone preview with one finger and a pinch, set the background colour,
   trim, change speed, add fade, brightness, contrast and text.
3. **Save**: build the animation, then install it with one tap or save the module `.zip`.
4. **Tools**: back up your stock animation, restore the original animation, reboot.

## Features

- Video and GIF input, trim up to 60 s, speed, fade in and out
- Live preview with free move and zoom, and a choice of background colour (or "Match video")
- Boot and shutdown animations made together
- Any Samsung screen size ("Match my phone" reads yours)
- Quality presets, dithering and a target file size
- Check against your phone's own Samsung decoder
- Open any `.qmg` to preview it or save it as a GIF
- Backup of your stock animations and a one-tap "Restore original animation"
- Bootloop guard: if the phone fails to boot 3 times in a row, the module turns itself off

## If something goes wrong

- The animation does not show: with KernelSU you need a metamodule (for example meta-overlayfs).
- The phone does not boot: the bootloop guard turns the module off after 3 failed boots. You can also remove the
  folder `/data/adb/modules/qmgstudio_anim` from recovery or safe mode.
- Back up your stock animation first (Tools tab).

## Status

The encoder is checked bit-exact against Samsung's own decoder library for several screen sizes. It is not tested on
every phone. The bootloop guard still needs more testing on real devices.

## License

[MIT](LICENSE)

Made by xBooM in Sri Lanka, with help from Claude.
