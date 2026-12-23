package com.zeroui.kit.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.zeroui.kit.theme.ThemeSettings
import com.zeroui.kit.theme.UiStyle
import com.zeroui.kit.theme.ZeroTheme
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Checks the page frame in both styles. */
@OptIn(ExperimentalTestApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class PageTest {
    @Test
    fun contentPinnedUnderTheTitleShowsInEveryStyle() {
        for (style in UiStyle.entries) {
            runComposeUiTest {
                setContent {
                    ZeroTheme(ThemeSettings(style = style)) {
                        ZeroPageFrame(title = "Title", topBarBottom = { Text("Pinned") }) { Text("Body") }
                    }
                }
                onNodeWithText("Pinned").assertIsDisplayed()
            }
        }
    }

    @Test
    fun readablePaddingCentersContentInWideWindows() {
        val padding = PaddingValues(top = 10.dp, bottom = 20.dp)
        val narrow = readablePadding(padding, available = 360.dp)
        val wide = readablePadding(padding, available = 920.dp)
        assertEquals(0.dp, narrow.calculateLeftPadding(LayoutDirection.Ltr))
        assertEquals(100.dp, wide.calculateLeftPadding(LayoutDirection.Ltr))
        assertEquals(100.dp, wide.calculateRightPadding(LayoutDirection.Ltr))
        assertEquals(10.dp, wide.calculateTopPadding())
        assertEquals(20.dp, wide.calculateBottomPadding())
    }
}
