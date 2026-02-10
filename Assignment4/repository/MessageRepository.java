package Assignment4.repository;

import Assignment4.domain.Chat;
import Assignment4.domain.Message;
import java.util.List;

public interface    MessageRepository extends CrudRepository<Message, Long> {
    List<Message> findByChat(Chat chat);
}
