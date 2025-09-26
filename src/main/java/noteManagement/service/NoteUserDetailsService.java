package noteManagement.service;

import noteManagement.model.data.NoteUser;
import noteManagement.repository.NoteUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class NoteUserDetailsService implements UserDetailsService {

    @Autowired
    private NoteUserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        NoteUser user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new User(user.getUsername(), user.getPassword(), Collections.emptyList());
    }
}