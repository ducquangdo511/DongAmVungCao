package main.dao;

import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.User.User;
import main.util.FileContext;
import java.util.List;

public class UserDAO {
    private static final String FILE_NAME = "users.dat";

    public List<User> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public User findById(int id) {
        List<User> users = getAll();
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null; // Trả về null nếu không tìm thấy để Service tự quyết định xử lý
    }

    public User findByUsername(String username) {
        List<User> users = getAll();
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return user;
            }
        }
        return null;
    }

    public void save(User newUser) {
        List<User> users = getAll();

        // Kiểm tra xem Username đã tồn tại chưa
        if (findByUsername(newUser.getUsername()) != null) {
            throw new AppException(MessageConstant.ERR_USERNAME_EXISTS);
        }

        // Logic tự động tăng ID (Lấy ID lớn nhất hiện tại + 1)
        int maxId = 0;
        for (User u : users) {
            if (u.getId() > maxId) {
                maxId = u.getId();
            }
        }
        newUser.setId(maxId + 1); // Gán ID mới sinh ra cho user

        // Thêm vào danh sách và ghi đè lại file
        users.add(newUser);
        FileContext.writeToFile(FILE_NAME, users);
    }
    public void update(User updatedUser) {
        List<User> users = getAll();
        boolean isFound = false;

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == updatedUser.getId()) {
                // Kiểm tra nếu đổi username mà bị trùng với người khác
                User existingUsername = findByUsername(updatedUser.getUsername());
                if (existingUsername != null && existingUsername.getId() != updatedUser.getId()) {
                    throw new AppException(MessageConstant.ERR_USERNAME_EXISTS);
                }

                users.set(i, updatedUser); // Cập nhật tại vị trí i
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, users);
    }

    public void delete(int id) {
        List<User> users = getAll();
        boolean removed = users.removeIf(user -> user.getId() == id);

        if (!removed) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, users);
    }
}
