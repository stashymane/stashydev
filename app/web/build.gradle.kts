@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(kotlinLibs.plugins.multiplatform)
    alias(kotlinLibs.plugins.composeCompiler)
    alias(composeLibs.plugins.compose)

    id("multiplatform.target.wasmJs")
    id("plugins.webPreload")
}

kotlin {
    wasmJs {
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.app.common)

            implementation(composeLibs.jb.runtime)
            implementation(composeLibs.jb.ui)
            implementation(composeLibs.jb.components.resources)
        }
    }
}

webPreload {
    distribution {
        wasm = true
    }

    script("app-web.js")

    val resourcesPath = "/composeResources/dev.stashy.home"

    fetch("$resourcesPath/font/Inter-VariableFont_opsz_wght.ttf")
    fetch("$resourcesPath/font/PlayfairDisplay-VariableFont_wght.ttf")
    fetch("$resourcesPath/font/Geologica-VariableFont_CRSV,SHRP,slnt,wght.ttf")

    fetch("$resourcesPath/font/Inter-Italic-VariableFont_opsz_wght.ttf")
    fetch("$resourcesPath/font/PlayfairDisplay-Italic-VariableFont_wght.ttf")

    prefetch {
        val base = staticBaseUrl.get()
        fetch("$base/api/user.json")
        fetch("$base/api/repo.json")
    }
}
