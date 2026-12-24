# GLES-Mod native backend integration

This directory vendors the native GL-to-GLES implementation from https://github.com/youyiMC/GLES-Mod (LGPL-3.0-or-later).

The backend exports desktop OpenGL entry points and forwards/adapts them to the system OpenGL ES driver. It reuses the launcher's current EGL context; it is not an EGL implementation.

Upstream source notices are preserved. See LICENSE and THIRD-PARTY-NOTICES.md.

Upstream's verified baseline is Minecraft 1.21.1 / NeoForge. The ZalithLauncher integration for Minecraft 26.3 and 26.4 is experimental and must not be described as device-verified until tested on target hardware.
