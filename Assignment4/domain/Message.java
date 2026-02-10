package Assignment4.domain;

import java.time.LocalDateTime;

public abstract class Message {
    private Long id;
    private User sender;
    private Chat chat;
    private LocalDateTime timestamp;
    private MessageStatus status;

    protected Message(Long id, User sender, Chat chat) {
        this.id = id;
        this.sender = sender;
        this.chat = chat;
        this.timestamp = LocalDateTime.now();
        this.status = MessageStatus.SENT;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getSender() { return sender; }
    public void setSender(User sender) { this.sender = sender; }

    public Chat getChat() { return chat; }
    public void setChat(Chat chat) { this.chat = chat; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public MessageStatus getStatus() { return status; }
    public void setStatus(MessageStatus status) { this.status = status; }

    public abstract String getContentSummary();
}
