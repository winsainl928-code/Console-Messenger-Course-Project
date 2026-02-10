package Assignment4.service;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;
import Assignment4.domain.User;
import java.util.List;

public interface MessageService {
    Message sendTextMessage(Chat chat, User sender, String text);
    Message sendImageMessage(Chat chat, User sender, String imageUrl);
    List<Message> getMessages(Chat chat);
    void markAsRead(Message message);
}
