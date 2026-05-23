package main.services.impl;

import main.constant.MessageConstant;
import main.dao.UserDAO;
import main.exception.AppException;
import main.model.User.User;
import main.services.IUserService;
import java.util.List;
import main.util.SecurityUtil;

public class UserServiceImpl implements IUserService {

    private final UserDAO userDAO;

    public UserServiceImpl() {
        this.userDAO = new UserDAO();
    }

    @Override
    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);
        
        // 1. Băm mật khẩu người dùng nhập vào
        String hashedPassword = SecurityUtil.hashSHA256(password);
        
        // 2. So sánh mã băm thay vì plain text
        if (user == null || !user.getPassword().equals(hashedPassword)) {
            throw new AppException(MessageConstant.ERR_LOGIN_FAILED);
        }

        return user;
    }

    @Override
    public void register(User user) {
        // Khi tạo đối tượng User ở Controller, mật khẩu gốc đã được validate độ dài.
        // Tại đây, ta ghi đè mật khẩu bằng mã băm trước khi lưu.
        user.setPassword(SecurityUtil.hashSHA256(user.getPassword()));
        userDAO.save(user);
    }

    @Override
    public void updateProfile(User user) {
        userDAO.update(user);
    }

    @Override
    public void changePassword(int userId, String oldPassword, String newPassword) {
        User user = userDAO.findById(userId);
        if (user == null) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        // 1. Băm mật khẩu cũ để kiểm tra
        String hashedOldPassword = SecurityUtil.hashSHA256(oldPassword);
        if (!user.getPassword().equals(hashedOldPassword)) {
            throw new AppException(MessageConstant.ERR_WRONG_OLD_PASSWORD);
        }

        // 2. Phải validate mật khẩu MỚI nguyên bản TRƯỚC khi băm 
        // (Vì nếu băm xong mới ném vào setter thì chuỗi băm 64 ký tự sẽ luôn hợp lệ)
        if (newPassword == null || newPassword.length() < 6) {
            throw new AppException(MessageConstant.ERR_PASSWORD_WEAK);
        }

        // 3. Cập nhật bằng mật khẩu đã băm
        user.setPassword(SecurityUtil.hashSHA256(newPassword));
        userDAO.update(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.getAll();
    }
    @Override
    public void changePassword(String username, String currentPassword, String newPassword) throws Exception {
        // 1. Tìm kiếm User theo username từ cơ sở dữ liệu
        User user = userDAO.findByUsername(username);
        if (user == null) {
            throw new AppException(MessageConstant.ERR_USER_NOT_FOUND);
        }

        // 2. Băm mật khẩu hiện tại người dùng nhập vào để so sánh với Database
        String hashedCurrentPassword = SecurityUtil.hashSHA256(currentPassword);
        if (!user.getPassword().equals(hashedCurrentPassword)) {
            // Ném lỗi chuẩn để UIExceptionHandler tự động bắt và hiển thị thông báo lỗi lên màn hình
            throw new AppException("Mật khẩu hiện tại không chính xác!");
        }

        // 3. Kiểm tra độ dài mật khẩu mới trước khi thực hiện mã hóa băm
        if (newPassword == null || newPassword.length() < 6) {
            throw new AppException(MessageConstant.ERR_PASSWORD_WEAK);
        }

        // 4. Nếu đúng: Cập nhật mật khẩu bằng mã băm mới và ghi đè lưu lại vào DB/File
        user.setPassword(SecurityUtil.hashSHA256(newPassword));
        userDAO.update(user);
    }
}