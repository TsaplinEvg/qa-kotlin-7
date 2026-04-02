package notepad

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Навигация между экранами")
class NavigationTest {

    private lateinit var screen: NoteListScreen

    @BeforeEach
    fun setUp() {
        screen = NoteListScreen()
    }

    @Test
    @DisplayName("TC-18: Две заметки подряд — обе в списке")
    fun `TC-18 две заметки подряд обе в списке`() {
        val editor1 = screen.tapAddButton()
        editor1.typeText("Первая заметка")
        editor1.tapDone()

        val editor2 = screen.tapAddButton()
        editor2.typeText("Вторая заметка")
        editor2.tapDone()

        val notes = screen.getNotes()
        assertEquals(2, notes.size)
        assertTrue(notes.contains("Первая заметка"))
        assertTrue(notes.contains("Вторая заметка"))
    }

    @Test
    @DisplayName("TC-19: Открыть редактор и вернуться — список не изменился")
    fun `TC-19 открыть редактор и вернуться список не изменился`() {
        val editor = screen.tapAddButton()
        editor.tapBack()

        assertTrue(screen.isVisible)
        assertTrue(screen.getNotes().isEmpty())
    }

    @Test
    @DisplayName("TC-20: Тап по заметке открывает редактор с её текстом")
    fun `TC-20 тап по заметке открывает редактор с её текстом`() {
        val editor1 = screen.tapAddButton()
        editor1.typeText("Моя заметка")
        editor1.tapDone()

        val editor2 = screen.tapNote(0)

        assertEquals("Моя заметка", editor2.noteText)
        assertTrue(editor2.isVisible)
    }
}
