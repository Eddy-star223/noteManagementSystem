package noteManagement.repository;

import noteManagement.model.data.Note;
import noteManagement.model.data.NoteUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUser(NoteUser user );
}