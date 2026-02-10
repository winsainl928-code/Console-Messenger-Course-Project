package Assignment4.repository.impl;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;
import Assignment4.repository.MessageRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryMessageRepository implements MessageRepository {
    private final Map<Long, Message> storage = new HashMap<>();
    private long sequence = 0L;

    @Override
    public Message save(Message message) {
        if (message.getId() == null) {
            sequence++;
            message.setId(sequence);
        }
        storage.put(message.getId(), message);
        return message;
    }

    @Override
    public Message findById(Long id) { return storage.get(id); }

    @Override
    public List<Message> findAll() { return new ArrayList<>(storage.values()); }

    @Override
    public void deleteById(Long id) { storage.remove(id); }

    @Override
    public List<Message> findByChat(Chat chat) {
        List<Message> result = new ArrayList<>();
        for (Message m : storage.values()) {
            if (m.getChat().equals(chat)) {
                result.add(m);
            }
        }
        return result;
    }
}
