package Assignment4.app;

import Assignment4.domain.*;
import Assignment4.observer.ChatNotificationCenter;
import Assignment4.observer.ConsoleChatObserver;
import Assignment4.repository.*;
import Assignment4.repository.impl.*;
import Assignment4.service.*;
import Assignment4.service.impl.*;
import Assignment4.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Scanner;

public class ChatApplication {

    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ПРИЛОЖЕНИЯ MESSENGER ===");

        Scanner scanner = new Scanner(System.in);

        // Инициализация репозиториев
        UserRepository userRepository = new InMemoryUserRepository();
        ChatRepository chatRepository = new InMemoryChatRepository();
        MessageRepository messageRepository = new InMemoryMessageRepository();

        // Инициализация Observer
        ChatNotificationCenter notificationCenter = new ChatNotificationCenter();
        notificationCenter.addObserver(new ConsoleChatObserver());

        // Инициализация сервисов
        UserService userService = new UserServiceImpl(userRepository);
        ChatService chatService = new ChatServiceImpl(chatRepository);
        MessageService messageService = new MessageServiceImpl(messageRepository, notificationCenter);

        // === ИНТЕРАКТИВНАЯ ДЕМОНСТРАЦИЯ CRUD ===

        // 1 CREATE - Регистрация пользователей
        System.out.println("\n--- 1. РЕГИСТРАЦИЯ ПОЛЬЗОВАТЕЛЕЙ (CRUD: CREATE) ---");
        System.out.print("Введите имя первого пользователя: ");
        String user1Name = scanner.nextLine();
        User user1 = userService.registerUser(user1Name, user1Name + " profile");

        System.out.print("Введите имя второго пользователя: ");
        String user2Name = scanner.nextLine();
        User user2 = userService.registerUser(user2Name, user2Name + " profile");

        System.out.println("✅ Создано пользователей: " + userService.getAllUsers().size());
        System.out.println("Все пользователи:");
        userService.getAllUsers().forEach(System.out::println);

        // 2 CREATE - Создание чата
        System.out.println("\n--- 2. СОЗДАНИЕ ЧАТА (CRUD: CREATE) ---");
        Chat chat = chatService.createPrivateChat(user1, user2);
        System.out.println("✅ Создан чат: " + chat.getName());

        // 3 CREATE - Отправка сообщений (Observer сработает автоматически!)
        System.out.println("\n--- 3. ОТПРАВКА СООБЩЕНИЙ (CRUD: CREATE + Observer) ---");
        System.out.print("Введите сообщение от " + user1.getUsername() + ": ");
        String msg1 = scanner.nextLine();
        messageService.sendTextMessage(chat, user1, msg1);

        System.out.print("Введите сообщение от " + user2.getUsername() + ": ");
        String msg2 = scanner.nextLine();
        messageService.sendTextMessage(chat, user2, msg2);

        // 4 READ - Чтение истории
        System.out.println("\n--- 4. ЧТЕНИЕ ИСТОРИИ (CRUD: READ) ---");
        List<Message> history = messageService.getMessages(chat);
        System.out.println("История сообщений в чате '" + chat.getName() + "':");
        for (Message m : history) {
            System.out.println("  " + m.getTimestamp().toLocalTime() + " | " +
                    m.getSender().getUsername() + ": " + m.getContentSummary() +
                    " [" + m.getStatus() + "]");
        }

        // 5 UPDATE - Изменение статуса
        System.out.println("\n--- 5. ОБНОВЛЕНИЕ СТАТУСА (CRUD: UPDATE) ---");
        if (!history.isEmpty()) {
            Message firstMsg = history.get(0);
            System.out.println("Было: " + firstMsg.getStatus());
            messageService.markAsRead(firstMsg);
            System.out.println("✅ Стало: " + firstMsg.getStatus());
        }

        // 6 DELETE - Удаление пользователя
        System.out.println("\n--- 6. УДАЛЕНИЕ ПОЛЬЗОВАТЕЛЯ (CRUD: DELETE) ---");
        System.out.print("Введите имя пользователя для удаления: ");
        String deleteName = scanner.nextLine();
        User toDelete = userService.findByUsername(deleteName);
        if (toDelete != null) {
            userRepository.deleteById(toDelete.getId());
            System.out.println("✅ Пользователь '" + deleteName + "' удалён");
            System.out.println("Осталось пользователей: " + userService.getAllUsers().size());
        } else {
            System.out.println("❌ Пользователь '" + deleteName + "' не найден");
        }

        System.out.println("\n=== ДЕМОНСТРАЦИЯ CRUD И SOLID ЗАВЕРШЕНА ===");
        System.out.println("Observer: уведомления о сообщениях работают автоматически!");

        scanner.close();
    }
}
