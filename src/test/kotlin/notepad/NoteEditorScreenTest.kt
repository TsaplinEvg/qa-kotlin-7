package notepad

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Экран 2 — Редактор заметки")
class NoteEditorScreenTest {

    private lateinit var listScreen: NoteListScreen
    private lateinit var editor: NoteEditorScreen

    @BeforeEach
    fun setUp() {
        listScreen = NoteListScreen()
        editor = listScreen.tapAddButton()
    }

    @Test
    @DisplayName("TC-09: Редактор открывается после нажатия +")
    fun `TC-09 редактор открывается после нажатия плюс`() {
        assertTrue(editor.isVisible)
    }

    @Test
    @DisplayName("TC-10: Поле ввода изначально пустое")
    fun `TC-10 поле ввода изначально пустое`() {
        assertEquals("", editor.noteText)
    }

    @Test
    @DisplayName("TC-11: Можно ввести текст в поле")
    fun `TC-11 можно ввести текст в поле`() {
        editor.typeText("Моя заметка")
        assertEquals("Моя заметка", editor.noteText)
    }

    @Test
    @DisplayName("TC-12: На экране есть кнопки Back, Поделиться, Сделано")
    fun `TC-12 на экране есть все кнопки`() {
        assertTrue(editor.visibleButtons.contains("Back"))
        assertTrue(editor.visibleButtons.contains("Поделиться"))
        assertTrue(editor.visibleButtons.contains("Сделано"))
    }

    @Test
    @DisplayName("TC-13: Share Sheet закрыт по умолчанию")
    fun `TC-13 share sheet закрыт по умолчанию`() {
        assertFalse(editor.isShareSheetVisible)
    }

    @Test
    @DisplayName("TC-14: Сделано сохраняет заметку и возвращает на экран 1")
    fun `TC-14 Сделано сохраняет заметку и возвращает на экран 1`() {
        editor.typeText("Важная заметка")
        editor.tapDone()

        assertFalse(editor.isVisible)
        assertTrue(listScreen.isVisible)
        assertTrue(listScreen.getNotes().contains("Важная заметка"))
    }

    @Test
    @DisplayName("TC-15: Back возвращает на экран 1 без сохранения")
    fun `TC-15 Back возвращает на экран 1 без сохранения`() {
        editor.typeText("Это не сохранится")
        editor.tapBack()

        assertFalse(editor.isVisible)
        assertTrue(listScreen.isVisible)
        assertTrue(listScreen.getNotes().isEmpty())
    }

    @Test
    @DisplayName("TC-16: Поделиться открывает Share Sheet")
    fun `TC-16 Поделиться открывает Share Sheet`() {
        editor.typeText("Отправить другу")
        editor.tapShare()
        assertTrue(editor.isShareSheetVisible)
    }

    @Test
    @DisplayName("TC-17: Share Sheet можно закрыть")
    fun `TC-17 Share Sheet можно закрыть`() {
        editor.tapShare()
        editor.dismissShareSheet()
        assertFalse(editor.isShareSheetVisible)
    }
}
