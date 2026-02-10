package Assignment4.service;

import Assignment4.domain.User;

import java.util.List;

public interface UserService {
    User registerUser(String username, String profileInfo);
    void setOnline(Long userId, boolean online);
    List<User> getAllUsers();
    User findByUsername(String username);
}
