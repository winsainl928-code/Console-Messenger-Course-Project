package Assignment4.service.impl;

import Assignment4.domain.Chat;
import Assignment4.domain.ChatType;
import Assignment4.domain.User;
import Assignment4.repository.ChatRepository;
import Assignment4.service.ChatService;

import java.util.List;

public class ChatServiceImpl implements ChatService {

    private final ChatRepository chatRepository;

    public ChatServiceImpl(ChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    @Override
    public Chat createPrivateChat(User user1, User user2) {
        Chat chat = new Chat(null, "Private: " + user1.getUsername() + "-" + user2.getUsername(), ChatType.PRIVATE);
        chat.getParticipants().add(user1);
        chat.getParticipants().add(user2);
        return chatRepository.save(chat);
    }

    @Override
    public Chat createGroupChat(String name, List<User> participants) {
        Chat chat = new Chat(null, name, ChatType.GROUP);
        chat.setParticipants(participants);
        return chatRepository.save(chat);
    }

    @Override
    public List<Chat> getChatsForUser(User user) {
        return chatRepository.findByParticipant(user);
    }
}
