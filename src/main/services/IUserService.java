package main.services;

import main.model.User.User;
import java.util.List;

public interface IUserService {
    User login(String username, String password);
    void register(User user);
    void updateProfile(User user);
    void changePassword(int userId, String oldPassword, String newPassword);
    List<User> getAllUsers();
    void changePassword(String username, String currentPassword, String newPassword) throws Exception;
}