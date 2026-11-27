package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.localization.AppLanguage

val PlayfairDisplayFontFamily = FontFamily(
    Font(R.font.playfair_display, FontWeight.Normal),
    Font(R.font.playfair_display, FontWeight.SemiBold),
    Font(R.font.playfair_display, FontWeight.Bold)
)

val PlusJakartaSansFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val NotoSansDevanagariFontFamily = FontFamily(
    Font(R.font.noto_sans_devanagari, FontWeight.Normal),
    Font(R.font.noto_sans_devanagari, FontWeight.Medium),
    Font(R.font.noto_sans_devanagari, FontWeight.SemiBold),
    Font(R.font.noto_sans_devanagari, FontWeight.Bold)
)

private val CrispLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None
)

@Suppress("DEPRECATION")
private val CrispPlatformStyle = PlatformTextStyle(includeFontPadding = false)

fun typographyForLanguage(language: AppLanguage): Typography {
    val displayFamily = when (language) {
        AppLanguage.ENGLISH -> PlayfairDisplayFontFamily
        AppLanguage.HINDI -> NotoSansDevanagariFontFamily
    }
    val bodyFamily = when (language) {
        AppLanguage.ENGLISH -> PlusJakartaSansFontFamily
        AppLanguage.HINDI -> NotoSansDevanagariFontFamily
    }

    return Typography(
        displaySmall = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 31.sp,
            lineHeight = 38.sp,
            letterSpacing = (-0.25).sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        headlineMedium = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            lineHeight = 32.sp,
            letterSpacing = (-0.15).sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        headlineSmall = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            lineHeight = 29.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        titleLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            lineHeight = 26.sp,
            letterSpacing = (-0.1).sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        titleMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 23.sp,
            letterSpacing = 0.05.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        titleSmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        bodyLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        bodyMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        bodySmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 17.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        labelLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.5.sp,
            lineHeight = 18.sp,
            letterSpacing = 0.1.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        labelMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.15.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        ),
        labelSmall = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 14.sp,
            letterSpacing = 0.2.sp,
            lineHeightStyle = CrispLineHeightStyle,
            platformStyle = CrispPlatformStyle
        )
    )
}

val Typography = typographyForLanguage(AppLanguage.ENGLISH)
