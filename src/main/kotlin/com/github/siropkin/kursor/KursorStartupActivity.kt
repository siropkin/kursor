package com.github.siropkin.kursor

import com.intellij.openapi.application.EDT
import com.intellij.openapi.editor.EditorFactory
import com.intellij.openapi.editor.event.EditorFactoryEvent
import com.intellij.openapi.editor.event.EditorFactoryListener
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


// Registered in plugin.xml for the whole application, so it also hears the editors of a project that is closing.
class KursorEditorListener: EditorFactoryListener {
    override fun editorCreated(event: EditorFactoryEvent) = Kursor.attach(event.editor)

    override fun editorReleased(event: EditorFactoryEvent) = Kursor.detach(event.editor)
}

// Only for editors that were open before the plugin was loaded (installed without a restart).
class KursorStartupActivity: ProjectActivity {
    override suspend fun execute(project: Project) {
        withContext(Dispatchers.EDT) {
            EditorFactory.getInstance().allEditors.forEach(Kursor::attach)
        }
    }
}
