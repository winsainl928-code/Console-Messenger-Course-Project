package Assignment4.observer;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;

import java.util.ArrayList;
import java.util.List;

public class ChatNotificationCenter implements ChatObservable {
    private final List<ChatObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(ChatObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(ChatObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyNewMessage(Chat chat, Message message) {
        for (ChatObserver observer : observers) {
            observer.onNewMessage(chat, message);
        }
    }
}
