package notepad

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Экран 1 — Список заметок")
class NoteListScreenTest {

    private lateinit var screen: NoteListScreen

    @BeforeEach
    fun setUp() {
        screen = NoteListScreen()
    }

    @Test
    @DisplayName("TC-01: Список пуст при первом запуске")
    fun `TC-01 список пуст при первом запуске`() {
        assertTrue(screen.getNotes().isEmpty())
    }

    @Test
    @DisplayName("TC-02: Экран отображается при запуске")
    fun `TC-02 экран отображается при запуске`() {
        assertTrue(screen.isVisible)
    }

    @Test
    @DisplayName("TC-03: Кнопка по умолчанию показывает Править")
    fun `TC-03 кнопка по умолчанию показывает Править`() {
        assertEquals("Править", screen.getEditButtonLabel())
    }

    @Test
    @DisplayName("TC-04: Нажатие Править меняет текст на Готово")
    fun `TC-04 нажатие Править меняет текст на Готово`() {
        screen.tapEditButton()
        assertEquals("Готово", screen.getEditButtonLabel())
    }

    @Test
    @DisplayName("TC-05: Повторное нажатие возвращает Править")
    fun `TC-05 повторное нажатие возвращает Править`() {
        screen.tapEditButton()
        screen.tapEditButton()
        assertEquals("Править", screen.getEditButtonLabel())
    }

    @Test
    @DisplayName("TC-06: Нажатие + открывает экран редактора")
    fun `TC-06 нажатие плюс открывает экран редактора`() {
        val editor = screen.tapAddButton()
        assertTrue(editor.isVisible)
        assertFalse(screen.isVisible)
    }

    @Test
    @DisplayName("TC-07: Сохранённая заметка появляется в списке")
    fun `TC-07 сохранённая заметка появляется в списке`() {
        val editor = screen.tapAddButton()
        editor.typeText("Тестовая заметка")
        editor.tapDone()
        assertTrue(screen.getNotes().contains("Тестовая заметка"))
    }

    @Test
    @DisplayName("TC-08: Заметку можно удалить в режиме редактирования")
    fun `TC-08 заметку можно удалить в режиме редактирования`() {
        val editor = screen.tapAddButton()
        editor.typeText("Удалить меня")
        editor.tapDone()

        screen.tapEditButton()
        screen.deleteNote(0)
        screen.tapEditButton()

        assertTrue(screen.getNotes().isEmpty())
    }
}
