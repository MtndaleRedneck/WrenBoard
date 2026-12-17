package org.futo.inputmethod.latin.uix.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.booleanPreferencesKey
import org.futo.inputmethod.latin.R
import org.futo.inputmethod.latin.uix.KeyboardColorScheme
import org.futo.inputmethod.latin.uix.SettingsKey
import org.futo.inputmethod.latin.uix.extendedDarkColorScheme
import org.futo.inputmethod.latin.uix.theme.UixThemeAuto
import org.futo.inputmethod.latin.uix.theme.UixThemeWrapper

/** WrenBoard 1.2 Settings look (render 10_settings_main_rev). false = FUTO's look, following the keyboard theme. */
val WrenSettingsStyle = SettingsKey(booleanPreferencesKey("wren_settings_style"), true)

object WrenSettingsColors {
    val Orange = Color(0xFFFF8714)
    val OrangeTop = Color(0xFFFB9E2E)
    val OrangeBottom = Color(0xFFF97C02)
    val PageTop = Color(0xFF141414)
    val PageBottom = Color(0xFF141414)
    val CardTop = Color(0xFF2E2E36)
    val CardBottom = Color(0xFF26262D)
    val Title = Color(0xFFF5F5F7)
    val Sub = Color(0xFF9696A0)
    val Chevron = Color(0xFF5C5C66)
    val Divider = Color(0x219696A0)
    val ChipDarkTop = Color(0xFF34343D)
    val ChipDarkBottom = Color(0xFF232328)
}

private val wrenSettingsScheme: KeyboardColorScheme by lazy {
    val c = WrenSettingsColors
    val s = extendedDarkColorScheme(
        primary = c.Orange, onPrimary = c.PageTop,
        primaryContainer = c.OrangeBottom, onPrimaryContainer = c.PageTop,
        secondary = c.Title, onSecondary = c.PageTop,
        secondaryContainer = c.ChipDarkTop, onSecondaryContainer = c.Orange,
        tertiary = c.OrangeTop, onTertiary = c.PageTop,
        tertiaryContainer = c.ChipDarkTop, onTertiaryContainer = c.Orange,
        error = Color(0xFFF2A7A9), onError = Color(0xFF783032),
        errorContainer = Color(0xFF801A20), onErrorContainer = Color(0xFFF2C2C5),
        outline = c.Chevron, outlineVariant = Color(0xFF3A3A42),
        surface = c.PageTop, onSurface = c.Title, onSurfaceVariant = c.Sub,
        surfaceContainerHighest = c.CardTop,
        keyboardSurface = Color(0xFF3C3C3C), keyboardContainer = Color(0xFF232323),
        keyboardContainerVariant = Color(0xFF1C1C1C), onKeyboardContainer = c.Orange,
        keyboardPress = Color(0xFF565656),
        primaryTransparent = c.Orange.copy(alpha = 0.3f),
        onSurfaceTransparent = c.Title.copy(alpha = 0.1f),
    )
    s.copy(base = s.base.copy(
        surfaceVariant = c.CardBottom,
        surfaceContainerLowest = c.PageBottom,
        surfaceContainerLow = c.PageTop,
        surfaceContainer = c.CardBottom,
        surfaceContainerHigh = c.CardTop,
        surfaceBright = c.CardTop,
        surfaceDim = c.PageBottom,
        inverseSurface = c.Title,
        inverseOnSurface = c.PageTop,
        inversePrimary = c.OrangeBottom,
        surfaceTint = c.Orange,
    ))
}

/** Settings use the WrenBoard palette (black and orange) unless the user turns the style off. */
@Composable
fun WrenSettingsTheme(content: @Composable () -> Unit) {
    if (useDataStoreValue(WrenSettingsStyle)) {
        UixThemeWrapper(colorScheme = wrenSettingsScheme) {
            CompositionLocalProvider(LocalWrenStyle provides true, content = content)
        }
    } else {
        UixThemeAuto(content)
    }
}


object WrenFlat {
    // Settings colors.
    val Page = Color(0xFF1B1B1E)
    val Bar = Color(0xFF1B1B1E)
    val HeaderBtn = Color(0xFF232328)
    val Title = Color(0xFFF5F5F7)
    val Sub = Color(0xFFA0A0AA)
    val Icon = Color(0xFFEDEDED)
    // Cards carry the subtle vertical ombre: Card2 at the top, Card at the bottom.
    val Card = Color(0xFF26262D)
    val CardTop = Color(0xFF2E2E36)
    val CardBottom = Color(0xFF26262D)
    val CardSub = Color(0xFFA0A0AA)
    val CardChevron = Color(0xFFB4B4BC)
    // Lighten the top of the orange gradient by 20%.
    val Orange = Color(0xFFF97C02)
    val ButtonText = Color(0xFF0C0C0E)
}

/** The standard card surface: Card2 (#2E2E36) at the top to Card (#26262D) at the bottom. */
val wrenCardBrush: Brush get() = Brush.verticalGradient(listOf(WrenFlat.CardTop, WrenFlat.CardBottom))

/** The ombre recipe on the accent: lightened 20% on top, the accent itself at the bottom. */
fun wrenOmbreBrush(accent: Color): Brush = Brush.verticalGradient(listOf(
    Color(
        red = accent.red + (1f - accent.red) * 0.20f,
        green = accent.green + (1f - accent.green) * 0.20f,
        blue = accent.blue + (1f - accent.blue) * 0.20f,
    ),
    accent,
))

/** True wherever the WrenBoard settings look is on (the whole Settings activity). */
val LocalWrenStyle = staticCompositionLocalOf { false }

/** True on WrenBoard's own list pages: rows drop FUTO's 48 dp icon gutter and trailing arrows (mock-up rows). */
val LocalWrenFlatRows = staticCompositionLocalOf { false }

val wrenPageBrush: Brush get() = Brush.verticalGradient(listOf(WrenFlat.Page, WrenFlat.Page))

/** The shared header row: 12 dp top padding, a 48 dp row of square rounded header buttons, 20 sp bold title, 8 dp bottom padding. */
@Composable
fun WrenTopBar(title: String, onBack: (() -> Unit)?, onSearch: (() -> Unit)? = null, titleIcon: Int? = null) {
    Row(
        Modifier.fillMaxWidth().background(WrenFlat.Bar).padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            Box(Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(WrenFlat.HeaderBtn).clickable(onClickLabel = "Navigate back", onClick = onBack), contentAlignment = Alignment.Center) {
                Icon(painterResource(R.drawable.wren_set_ic_back), contentDescription = "Back", tint = WrenFlat.Icon, modifier = Modifier.size(24.dp))
            }
        }
        if (titleIcon != null) {
            // The FUTO page shows the FUTO logo mark before its title (mock-up 19).
            Spacer(Modifier.width(8.dp))
            Icon(painterResource(titleIcon), contentDescription = null, tint = WrenFlat.Icon, modifier = Modifier.size(24.dp))
        }
        Text(
            title, color = WrenFlat.Title, fontSize = 20.sp, fontWeight = FontWeight.Bold, maxLines = 1,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )
        if (onSearch != null) {
            Box(Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(WrenFlat.HeaderBtn).clickable(onClick = onSearch), contentAlignment = Alignment.Center) {
                Icon(painterResource(R.drawable.wren_set_ic_search), contentDescription = androidx.compose.ui.res.stringResource(R.string.settings_search_menu_title), tint = WrenFlat.Icon, modifier = Modifier.size(24.dp))
            }
        }
    }
}

/** Orange section label: 14 sp medium, 22 dp above, 8 dp below, 16 dp in. */
@Composable
fun WrenFlatSectionLabel(text: String) {
    Text(
        text, color = WrenFlat.Orange, fontSize = 14.sp, fontWeight = FontWeight.Medium, lineHeight = 20.sp,
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 22.dp, bottom = 8.dp)
    )
}

/** One home row: 24 dp outline icon at 16 dp, title at 72 dp, 54 dp tall. */
@Composable
fun WrenHomeRow(title: String, icon: Int, iconSize: androidx.compose.ui.unit.Dp = 24.dp, subtitle: String? = null, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 54.dp).clickable(onClick = onClick).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) {
            Icon(painterResource(icon), contentDescription = null, tint = WrenFlat.Icon, modifier = Modifier.size(iconSize))
        }
        Spacer(Modifier.width(32.dp))
        Column(Modifier.weight(1f).padding(vertical = 10.dp)) {
            Text(title, color = WrenFlat.Title, fontSize = 16.sp, fontWeight = FontWeight.Medium, lineHeight = 21.sp)
            subtitle?.let { Text(it, color = WrenFlat.Sub, fontSize = 13.sp, lineHeight = 18.sp) }
        }
    }
}

/** The standard settings card: 20 dp corners, 16 dp inner padding, 16 dp side margins, 14 dp above, subtle card ombre. */
@Composable
fun WrenBottomCard(title: String?, titleGap: androidx.compose.ui.unit.Dp = 10.dp, titleAction: (@Composable () -> Unit)? = null, content: @Composable () -> Unit) {
    Column(
        Modifier.padding(start = 16.dp, end = 16.dp, top = 14.dp).fillMaxWidth()
            .clip(RoundedCornerShape(20.dp)).background(wrenCardBrush).padding(16.dp)
    ) {
        if (title != null) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(title, color = WrenFlat.Title, fontSize = 19.sp, fontWeight = FontWeight.Bold, lineHeight = 24.sp, modifier = Modifier.weight(1f))
                titleAction?.invoke()
            }
            Spacer(Modifier.height(titleGap))
        }
        content()
    }
}

/** Orange gradient button with a dark label.
 *  6 dp shadow at rest (2 dp pressed), 0.94 scale and a 15% black overlay while pressed (about 90 ms down,
 *  120 ms back up), and 0.45 alpha with no shadow when disabled. Default corners 18 dp; the Updates card's
 *  "Check for updates" button uses 14 dp. */
@Composable
fun WrenOrangeButton(label: String, enabled: Boolean = true, cornerDp: androidx.compose.ui.unit.Dp = 18.dp, onClick: () -> Unit) {
    val interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = androidx.compose.animation.core.tween(if (pressed) 90 else 120), label = "ombreScale"
    )
    val elevation by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (!enabled) 0.dp else if (pressed) 2.dp else 6.dp,
        animationSpec = androidx.compose.animation.core.tween(if (pressed) 90 else 120), label = "ombreShadow"
    )
    val shape = RoundedCornerShape(cornerDp)
    Box(
        Modifier.fillMaxWidth().height(48.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .shadow(elevation, shape)
            .clip(shape)
            .background(wrenOmbreBrush(WrenFlat.Orange))
            .clickable(interactionSource = interactionSource, indication = null,
                enabled = enabled, role = androidx.compose.ui.semantics.Role.Button, onClick = onClick)
            .then(if (enabled) Modifier else Modifier.alpha(0.45f)),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = WrenFlat.ButtonText, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        if (pressed) Box(Modifier.matchParentSize().background(Color.Black.copy(alpha = 0.15f)))
    }
}

/** Rounded card (1008 x n px at 36 px in), with the faint orange top hairline from the render. */
@Composable
fun WrenCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(15.dp)
    Box(
        modifier.padding(horizontal = 14.dp).fillMaxWidth().clip(shape)
            .background(Brush.verticalGradient(listOf(WrenSettingsColors.CardTop, WrenSettingsColors.CardBottom)))
            .border(0.6.dp, Color(0x09FFFFFF), shape)
    ) {
        Column(Modifier.fillMaxWidth()) { content() }
        Box(
            Modifier.fillMaxWidth().height(1.dp).background(
                Brush.horizontalGradient(listOf(Color(0x00FB9E2E), Color(0x8CFB9E2E), Color(0x8CF97C02), Color(0x00F97C02)))
            )
        )
    }
}

@Composable
fun WrenSectionLabel(text: String) {
    Text(
        text, color = WrenSettingsColors.Orange, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp,
        modifier = Modifier.padding(start = 29.dp, top = 19.dp, bottom = 10.dp)
    )
}

/** One row: orange chip (or dark chip with orange icon), title, grey subtitle, chevron. 180 px tall. */
@Composable
fun WrenNavRow(
    title: String, subtitle: String?, icon: Int, dark: Boolean = false, divider: Boolean = true,
    modifier: Modifier = Modifier, onClick: () -> Unit
) {
    Column(modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.fillMaxWidth().heightIn(min = 68.6.dp).padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Spacer(Modifier.width(15.dp))
            val chipShape = RoundedCornerShape(12.dp)
            Box(
                Modifier.size(42.7.dp).clip(chipShape).background(
                    if (dark) Brush.verticalGradient(listOf(WrenSettingsColors.ChipDarkTop, WrenSettingsColors.ChipDarkBottom))
                    else Brush.verticalGradient(listOf(WrenSettingsColors.OrangeTop, WrenSettingsColors.OrangeBottom))
                ).then(if (dark) Modifier.border(0.8.dp, WrenSettingsColors.Orange.copy(alpha = 0.55f), chipShape) else Modifier),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(icon), contentDescription = null, tint = if (dark) WrenSettingsColors.Orange else WrenSettingsColors.PageTop, modifier = Modifier.size(23.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = WrenSettingsColors.Title, fontSize = 18.sp, fontWeight = FontWeight.Medium, lineHeight = 23.sp)
                if (subtitle != null) Text(subtitle, color = WrenSettingsColors.Sub, fontSize = 12.5.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 2.dp))
            }
            Icon(painterResource(R.drawable.wren_ic_chevron_right), contentDescription = null, tint = WrenSettingsColors.Chevron, modifier = Modifier.padding(start = 4.dp, end = 10.dp).size(20.dp))
        }
        if (divider) Box(Modifier.padding(start = 72.dp).fillMaxWidth().height(0.8.dp).background(WrenSettingsColors.Divider))
    }
}

/** The mock-up switch: 36 x 14 dp track, 20 dp thumb; orange when on, grey when off. Drawn only; the row toggles. */
@Composable
fun WrenSwitchVisual(checked: Boolean, disabled: Boolean = false) {
    Box(Modifier.padding(start = 16.dp).width(40.dp).height(20.dp).then(if (disabled) Modifier.alpha(0.5f) else Modifier), contentAlignment = Alignment.Center) {
        Box(
            Modifier.width(36.dp).height(14.dp).clip(RoundedCornerShape(7.dp))
                .background(if (checked) WrenFlat.Orange.copy(alpha = 0.5f) else Color(0xFF5A5A5A))
        )
        Box(
            Modifier.align(if (checked) Alignment.CenterEnd else Alignment.CenterStart)
                .shadow(2.dp, RoundedCornerShape(10.dp))
                .size(20.dp).clip(RoundedCornerShape(10.dp))
                .background(if (checked) WrenFlat.Orange else Color(0xFFBDBDBD))
        )
    }
}
