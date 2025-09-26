package noteManagement.service;

import noteManagement.model.data.Note;
//import noteManagement.model.data.NoteUser;
import noteManagement.model.data.NoteUser;
import noteManagement.repository.NoteRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note createNote(Note note) {
        return noteRepository.save(note);
    }

    public void deleteNote(Long id) {
        try {
            for (Note note : getAllNotes()) {
                if (note.getId().equals(id)) {
                    noteRepository.deleteById(id);
                }
            }
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found");
        }
    }
    public List<Note> getNotesByUser(NoteUser user) {
        return noteRepository.findByUser(user);
    }
}