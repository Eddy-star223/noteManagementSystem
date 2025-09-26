package noteManagement.controller;

import noteManagement.model.data.Note;
import noteManagement.model.data.NoteUser;
import noteManagement.repository.NoteUserRepository;
import noteManagement.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5502")
@RestController
@RequestMapping("/api/notes")
public class NoteController {
    private final NoteService noteService;
    private final NoteUserRepository userRepo;

    public NoteController(NoteService noteService, NoteUserRepository userRepo) {
        this.noteService = noteService;
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<Note> getNotes(Principal principal) {
        System.out.println(principal.toString());
        NoteUser user = userRepo.findByUsername(principal.getName())
                                          .orElseThrow(() -> new RuntimeException("User not found"));
        return noteService.getNotesByUser(user);
    }


    @PostMapping
    public Note createNote(@RequestBody Note note, Principal principal) {
        NoteUser user = userRepo.findByUsername(principal.getName())
                                .orElseThrow(() -> new RuntimeException("User not found"));
        note.setUser(user);
        return noteService.createNote(note);
    }


    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable("id") Long id) {
        noteService.deleteNote(id);
    }


}