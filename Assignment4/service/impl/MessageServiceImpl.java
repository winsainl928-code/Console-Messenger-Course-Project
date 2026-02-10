package Assignment4.service.impl;

import Assignment4.domain.*;
import Assignment4.observer.ChatObservable;
import Assignment4.repository.MessageRepository;
import Assignment4.service.MessageService;

import java.util.List;

public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final ChatObservable chatObservable;

    public MessageServiceImpl(MessageRepository messageRepository,
                              ChatObservable chatObservable) {
        this.messageRepository = messageRepository;
        this.chatObservable = chatObservable;
    }

    @Override
    public Message sendTextMessage(Chat chat, User sender, String text) {
        Message message = new TextMessage(null, sender, chat, text);
        messageRepository.save(message);
        chat.getMessages().add(message);


        chatObservable.notifyNewMessage(chat, message);
        return message;
    }

    @Override
    public Message sendImageMessage(Chat chat, User sender, String imageUrl) {
        Message message = new ImageMessage(null, sender, chat, imageUrl);
        messageRepository.save(message);
        chat.getMessages().add(message);

        chatObservable.notifyNewMessage(chat, message);
        return message;
    }

    @Override
    public List<Message> getMessages(Chat chat) {
        return messageRepository.findByChat(chat);
    }

    @Override
    public void markAsRead(Message message) {
        message.setStatus(MessageStatus.READ);
        messageRepository.save(message);
    }
}