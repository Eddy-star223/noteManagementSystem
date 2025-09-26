package noteUserServiceTest;

import noteManagement.model.data.Note;
import noteManagement.model.data.NoteUser;
import noteManagement.repository.NoteRepository;
import noteManagement.service.NoteService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class NoteTest {

    @Test
    public void testCreateNote_Success() {
        NoteRepository mockRepo = Mockito.mock(NoteRepository.class);
        NoteService service = new NoteService(mockRepo);

        Note note = new Note();
        note.setTitle("My Note");
        note.setContent("Test note");

        Mockito.when(mockRepo.save(note)).thenReturn(note);

        Note result = service.createNote(note);
        assertEquals("My Note", result.getTitle());
        assertEquals("Test note", result.getContent());
    }

    @Test
    public void testGetNotesByUser_WithNotes() {
        NoteRepository mockRepo = Mockito.mock(NoteRepository.class);
        NoteService service = new NoteService(mockRepo);

        NoteUser user = new NoteUser();
        user.setUsername("wyser");

        Note note1 = new Note(); note1.setContent("Note 1");
        Note note2 = new Note(); note2.setContent("Note 2");

        List<Note> notes = Arrays.asList(note1, note2);
        Mockito.when(mockRepo.findByUser(user)).thenReturn(notes);

        List<Note> result = service.getNotesByUser(user);
        assertEquals(2, result.size());
    }

    @Test
    public void testGetNotesByUser_NoNotes() {
        NoteRepository mockRepo = Mockito.mock(NoteRepository.class);
        NoteService service = new NoteService(mockRepo);

        NoteUser user = new NoteUser();
        user.setUsername("ghost");

        Mockito.when(mockRepo.findByUser(user)).thenReturn(Collections.emptyList());

        List<Note> result = service.getNotesByUser(user);
        assertTrue(result.isEmpty());
    }
}