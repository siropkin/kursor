package com.github.siropkin.kursor

import com.intellij.openapi.editor.EditorFactory
import com.intellij.testFramework.fixtures.BasePlatformTestCase

class KursorLifecycleTest : BasePlatformTestCase() {
    // https://github.com/siropkin/kursor/issues/57
    fun testKursorIsAddedOnceAndRemovedWithItsEditor() {
        val factory = EditorFactory.getInstance()
        val editor = factory.createEditor(factory.createDocument("text"))
        val content = editor.contentComponent
        try {
            assertEquals(1, content.components.count { it is Kursor })
            Kursor.attach(editor)
            assertEquals(1, content.components.count { it is Kursor })
        } finally {
            factory.releaseEditor(editor)
        }
        assertEquals(0, content.components.count { it is Kursor })
    }
}
