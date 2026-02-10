package Assignment4.observer;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;

public class ConsoleChatObserver implements ChatObserver {
    @Override
    public void onNewMessage(Chat chat, Message message) {
        System.out.println("[NOTIFICATION] New message in chat '" + chat.getName() +
                "': " + message.getContentSummary() + " (from " + message.getSender().getUsername() + ")");
    }
}
