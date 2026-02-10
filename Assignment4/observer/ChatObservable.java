package Assignment4.observer;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;

public interface ChatObservable {
    void addObserver(ChatObserver observer);
    void removeObserver(ChatObserver observer);
    void notifyNewMessage(Chat chat, Message message);
}
