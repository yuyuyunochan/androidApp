package dev.icerock.education.gitview.ui.theme

import androidx.compose.ui.graphics.Color

fun colorForLanguage(language: String?): Color {
    return when (language) {
        "Kotlin" -> LangKotlin
        "JavaScript" -> LangJavaScript
        "Java" -> LangJava
        "Python" -> LangPython
        "Swift" -> LangSwift
        "TypeScript" -> LangTypeScript
        "C++" -> LangCpp
        "C" -> LangC
        "Go" -> LangGo
        "Rust" -> LangRust
        "Ruby" -> LangRuby
        "HTML" -> LangHtml
        "CSS" -> LangCss
        "Shell" -> LangShell
        "Dart" -> LangDart
        "PHP" -> LangPhp
        else -> LangUnknown
    }
}