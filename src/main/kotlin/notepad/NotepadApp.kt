package notepad

enum class EditButtonState { EDIT, DONE }

class NoteListScreen {

    private val notes = mutableListOf<String>()

    var editButtonState: EditButtonState = EditButtonState.EDIT
        private set

    var isVisible: Boolean = true
        private set

    fun getNotes(): List<String> = notes.toList()

    fun getEditButtonLabel(): String = when (editButtonState) {
        EditButtonState.EDIT -> "Править"
        EditButtonState.DONE -> "Готово"
    }

    fun tapEditButton() {
        editButtonState = when (editButtonState) {
            EditButtonState.EDIT -> EditButtonState.DONE
            EditButtonState.DONE -> EditButtonState.EDIT
        }
    }

    fun tapAddButton(): NoteEditorScreen {
        isVisible = false
        return NoteEditorScreen(
            onSave = { text ->
                notes.add(text)
                isVisible = true
            },
            onBack = {
                isVisible = true
            }
        )
    }

    fun tapNote(index: Int): NoteEditorScreen {
        require(index in notes.indices) { "Нет заметки с индексом $index" }
        isVisible = false
        val original = notes[index]
        return NoteEditorScreen(
            initialText = original,
            onSave = { newText ->
                notes[index] = newText
                isVisible = true
            },
            onBack = {
                isVisible = true
            }
        )
    }

    fun deleteNote(index: Int) {
        require(editButtonState == EditButtonState.DONE) {
            "Удаление доступно только в режиме редактирования"
        }
        require(index in notes.indices) { "Нет заметки с индексом $index" }
        notes.removeAt(index)
    }
}

class NoteEditorScreen(
    initialText: String = "",
    private val onSave: (String) -> Unit,
    private val onBack: () -> Unit
) {
    var noteText: String = initialText
        private set

    var isVisible: Boolean = true
        private set

    var isShareSheetVisible: Boolean = false
        private set

    val visibleButtons = listOf("Back", "Поделиться", "Сделано")

    fun typeText(text: String) {
        noteText = text
    }

    fun tapDone() {
        onSave(noteText)
        isVisible = false
    }

    fun tapBack() {
        onBack()
        isVisible = false
    }

    fun tapShare() {
        isShareSheetVisible = true
    }

    fun dismissShareSheet() {
        isShareSheetVisible = false
    }
}
