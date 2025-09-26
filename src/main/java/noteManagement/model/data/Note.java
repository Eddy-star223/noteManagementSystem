package noteManagement.model.data;

import jakarta.persistence.*;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private NoteUser user;

    public NoteUser getUser() {
        return user;
    }

    public void setUser(NoteUser user) {
        this.user = user;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public  Long getId() {
        return id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}

