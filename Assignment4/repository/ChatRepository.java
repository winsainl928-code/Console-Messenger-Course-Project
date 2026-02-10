package Assignment4.repository;

import Assignment4.domain.Chat;
import Assignment4.domain.User;
import java.util.List;

public interface ChatRepository extends CrudRepository<Chat, Long> {
    List<Chat> findByParticipant(User user);
}
