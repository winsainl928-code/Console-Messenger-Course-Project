package Assignment4.service;

import Assignment4.domain.Chat;
import Assignment4.domain.User;
import java.util.List;

public interface ChatService {
    Chat createPrivateChat(User user1, User user2);
    Chat createGroupChat(String name, List<User> participants);
    List<Chat> getChatsForUser(User user);
}
