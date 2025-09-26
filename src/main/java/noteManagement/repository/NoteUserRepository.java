package noteManagement.repository;

import noteManagement.model.data.NoteUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NoteUserRepository extends JpaRepository<NoteUser, Long> {
    Optional<NoteUser> findByUsername(String username);
}