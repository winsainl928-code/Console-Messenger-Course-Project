package Assignment4.observer;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;

public interface ChatObserver {
    void onNewMessage(Chat chat, Message message);
}
