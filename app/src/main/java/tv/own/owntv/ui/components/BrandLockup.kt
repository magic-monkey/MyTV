package tv.own.owntv.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.koinInject
import tv.own.owntv.R
import tv.own.owntv.core.brand.AppIcon
import tv.own.owntv.core.brand.AppIconSwitcher
import tv.own.owntv.core.settings.SettingsRepository
import tv.own.owntv.ui.theme.stageAccent

/**
 * The icon colour the launcher shows right now. The in-app logo follows it, not the saved choice, so
 * logo and home-screen icon change together after the restart.
 */
@Composable
fun rememberAppliedIcon(): AppIcon {
    val context = LocalContext.current
    return remember(context) { AppIconSwitcher.applied(context) }
}

/** Settings › Accent-colored logo: the play triangle of every in-app logo in the accent (default on). */
@Composable
private fun accentTriangle(): Color? {
    val settings: SettingsRepository = koinInject()
    val on by settings.brandAccentTriangle.collectAsStateWithLifecycle(initialValue = true)
    return if (on) stageAccent.accent else null
}

/**
 * The icon's flat mark: the M monogram with its play badge, drawn by `tools/brand/make_inapp_brand.py`
 * per colour. 32 dp and below takes the small drawing, whose stroke is thicker. The badge's gap is a
 * real cut-out (clip-path in the vector), so the mark sits on any card colour or artwork.
 *
 * With Accent-colored logo on, the badge's triangle is drawn again in the accent on top of the themed
 * one ([R.drawable.owntv_mark_tri]); [followAccent] false draws the icon as the launcher shows it (the
 * icon pickers).
 */
@Composable
fun BrandMark(icon: AppIcon, size: Dp, modifier: Modifier = Modifier, followAccent: Boolean = true) {
    val small = size <= 32.dp
    val accent = accentTriangle().takeIf { followAccent }
    Box(modifier.size(size)) {
        Image(painterResource(if (small) icon.markSmall else icon.mark), contentDescription = null, modifier = Modifier.fillMaxSize())
        if (accent != null) {
            Image(
                painterResource(if (small) R.drawable.owntv_mark_tri_small else R.drawable.owntv_mark_tri),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                colorFilter = ColorFilter.tint(accent),
            )
        }
    }
}

/**
 * The wordmark: "My" in cream, "TV" in [tv] (the accent), drawn from core's two vectors at [width].
 * Both share one viewport, so the height follows the drawing's own aspect ([WordmarkAspect]).
 */
@Composable
fun Wordmark(width: Dp, modifier: Modifier = Modifier, tv: Color = stageAccent.accent, my: Color = WordmarkCream) {
    Box(modifier.width(width).height(width * WordmarkAspect)) {
        Image(painterResource(R.drawable.owntv_wordmark_my), null, Modifier.fillMaxSize(), colorFilter = ColorFilter.tint(my))
        Image(painterResource(R.drawable.owntv_wordmark_tv), null, Modifier.fillMaxSize(), colorFilter = ColorFilter.tint(tv))
    }
}

/**
 * Height / width of the wordmark: "My" and "TV" are drawn on one 627.42 × 230.564 viewport (cap height
 * 178, the descender of "y" included). Constant so the lockup cannot drift from the artwork.
 */
private const val WordmarkAspect = 230.564f / 627.42f

val WordmarkCream = Color(0xFFFFF6EE)

/**
 * The lockup (Brand tab, C column): the mark, then the wordmark.
 *
 * The wordmark is [WordmarkRatio] × the mark's width, which puts its cap height at ~0.45 × the mark
 * (36 → 58 wide, cap ≈ 16 dp). The old lockup sat at 0.50 and its About page at 0.36 — the two never
 * agreed — so this is the middle, and both places now use it. Side by side the gap is 0.23 × the mark
 * (14 / 62); [stacked] (the preview pane) puts the mark above with a 0.2 × gap.
 */
@Composable
fun BrandLockup(
    modifier: Modifier = Modifier,
    markSize: Int = 36,
    stacked: Boolean = false,
) {
    val icon = rememberAppliedIcon()
    val parts = @Composable {
        BrandMark(icon, markSize.dp)
        // On a light theme "My" takes the text colour; the cream is for dark surfaces.
        Wordmark((markSize * WordmarkRatio).dp, my = if (tv.own.owntv.ui.theme.LocalStagePalette.current.isLight) tv.own.owntv.ui.theme.StageColors.Text else WordmarkCream)
    }
    if (stacked) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy((markSize * 0.2f).dp),
        ) { parts() }
    } else {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy((markSize * 0.23f).dp),
        ) { parts() }
    }
}

/** Wordmark width per unit of mark width: 1.60 keeps the cap at ~0.45 × the mark, both places. */
private const val WordmarkRatio = 1.60f
