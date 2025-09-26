package noteUserServiceTest;

import noteManagement.model.data.NoteUser;
import noteManagement.repository.NoteUserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class NoteUserTest {

    @Test
    public void testFindByUsername_UserExists() {
        NoteUserRepository mockRepo = Mockito.mock(NoteUserRepository.class);

        NoteUser user = new NoteUser();
        user.setUsername("wyser");
        user.setPassword("secure");

        Mockito.when(mockRepo.findByUsername("wyser"))
                .thenReturn(Optional.of(user));

        Optional<NoteUser> result = mockRepo.findByUsername("wyser");
        assertTrue(result.isPresent());
        assertEquals("wyser", result.get().getUsername());
    }
}