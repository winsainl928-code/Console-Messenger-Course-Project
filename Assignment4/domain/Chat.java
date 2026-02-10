package Assignment4.domain;

import java.util.ArrayList;
import java.util.List;

public class Chat {
    private Long id;
    private String name;
    private ChatType type;
    private List<User> participants = new ArrayList<>();
    private List<Message> messages = new ArrayList<>();

    public Chat(Long id, String name, ChatType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ChatType getType() { return type; }
    public void setType(ChatType type) { this.type = type; }

    public List<User> getParticipants() { return participants; }
    public void setParticipants(List<User> participants) { this.participants = participants; }

    public List<Message> getMessages() { return messages; }
    public void setMessages(List<Message> messages) { this.messages = messages; }
}
