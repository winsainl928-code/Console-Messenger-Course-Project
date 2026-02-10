package Assignment4.service.impl;

import Assignment4.domain.User;
import Assignment4.repository.UserRepository;
import Assignment4.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(String username, String profileInfo) {
        User user = new User(null, username);
        user.setProfileInfo(profileInfo);
        user.setOnline(true);
        return userRepository.save(user);
    }

    @Override
    public void setOnline(Long userId, boolean online) {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        user.setOnline(online);
        userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
