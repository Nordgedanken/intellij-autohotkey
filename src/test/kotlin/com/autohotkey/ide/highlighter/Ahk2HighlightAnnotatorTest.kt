package com.autohotkey.ide.highlighter

import com.autohotkey.AhkBasePlatformTestCase
import com.autohotkey.lang.core.Ahk2FileType
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors

class Ahk2HighlightAnnotatorTest : AhkBasePlatformTestCase() {
    fun `test directive is highlighted`() = checkInfoHighlighting("""<info descr="null">#Warn</info> All""")

    fun `test hotkey is highlighted`() = checkInfoHighlighting("""<info descr="null">^a::</info>MsgBox hi""")

    fun `test hotstring is highlighted`() = checkInfoHighlighting("""<info descr="null">:*:btw::</info>by the way""")

    fun `test directive with comma is not highlighted`() = checkInfoHighlighting("#Warn, All")

    fun `test function declaration name is highlighted`() =
        checkInfoHighlighting("""<info descr="null">Add</info>(x, y) { return x + y }""")

    fun `test function declaration with brace on next line is highlighted`() =
        checkInfoHighlighting(
            """
            <info descr="null">Add</info>(x, y)
            {
                return x + y
            }
            """.trimIndent(),
        )

    fun `test function call is not highlighted as a declaration`() = checkInfoHighlighting("Add(1, 2)")

    fun `test function declaration name uses the function declaration color`() {
        myFixture.configureByText(Ahk2FileType, "Add(x, y) { return x + y }")

        val info = myFixture.doHighlighting(HighlightSeverity.INFORMATION).single()

        assertEquals("Add", info.text)
        assertEquals(AhkHighlighterColor.FUNCTION_DECLARATION.textAttributesKey, info.forcedTextAttributesKey)
        assertSame(
            DefaultLanguageHighlighterColors.FUNCTION_DECLARATION,
            AhkHighlighterColor.FUNCTION_DECLARATION.textAttributesKey.fallbackAttributeKey,
        )
    }

    private fun checkInfoHighlighting(ahkCodeWAnnotationInfo: String) {
        myFixture.configureByText(Ahk2FileType, ahkCodeWAnnotationInfo)
        myFixture.checkHighlighting(false, true, false)
    }
}
