package Assignment4.repository.impl;

import Assignment4.domain.Chat;
import Assignment4.domain.User;
import Assignment4.repository.ChatRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryChatRepository implements ChatRepository {
    private final Map<Long, Chat> storage = new HashMap<>();
    private long sequence = 0L;

    @Override
    public Chat save(Chat chat) {
        if (chat.getId() == null) {
            sequence++;
            chat.setId(sequence);
        }
        storage.put(chat.getId(), chat);
        return chat;
    }

    @Override
    public Chat findById(Long id) { return storage.get(id); }

    @Override
    public List<Chat> findAll() { return new ArrayList<>(storage.values()); }

    @Override
    public void deleteById(Long id) { storage.remove(id); }

    @Override
    public List<Chat> findByParticipant(User user) {

        List<Chat> result = new ArrayList<>();
        for (Chat chat : storage.values()) {
            if (chat.getParticipants().contains(user)) {
                result.add(chat);
            }
        }
        return result;
    }
}
