/*
 * Zalith Launcher 2
 * Copyright (C) 2025-2026 MovTery and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package com.movtery.zalithlauncher.game.renderer.renderers

import com.movtery.zalithlauncher.game.renderer.RendererInterface

/**
 * Direct desktop-GL symbol implementation backed by the system GLES driver.
 *
 * This renderer is experimental. Upstream GLES-Mod validation is for MC 1.21.1;
 * MC 26.3 has not yet been verified on this launcher or on Mali hardware.
 */
object NativeGLES32Renderer : RendererInterface {
    override fun getRendererId(): String = "opengles3"

    override fun getUniqueIdentifier(): String = "c1d9d7c4-5b32-4f28-8f31-9c4d0e7a2632"

    override fun getRendererName(): String = "Native GLES 3.2 (Experimental)"

    override fun getRendererSummary(): String =
        "Direct system GLES backend. Experimental: MC 26.3 and Mali compatibility are not yet device-verified."

    override fun getMinMCVersion(): String = "26.3"

    override fun getMaxMCVersion(): String = "26.3"

    override fun getRendererEnv(): Lazy<Map<String, String>> = lazy {
        mapOf(
            "LIBGL_ES" to "3",
            "POJAV_GLES_MINOR_VERSION" to "2",
            "GLESMOD_ENABLE" to "1",
            "GLESMOD_ABI" to "1",
            "GLESMOD_LOG_LEVEL" to "1",
            "GLESMOD_TRACE" to "1",
            "GLESMOD_STATE_CACHE" to "1"
        )
    }

    override fun getDlopenLibrary(): Lazy<List<String>> = lazy { emptyList() }

    override fun getRendererLibrary(): String = "libgl_gles.so"

    override fun getRendererEGL(): String = "libEGL.so"
}
