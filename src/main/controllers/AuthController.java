package main.controllers;

import main.constant.MessageConstant;
import main.model.User.Role;
import main.exception.AppException;
import main.exception.UIExceptionHandler;
import main.model.User.User;
import main.services.IUserService;
import javax.swing.JOptionPane;
import java.awt.Component;

public class AuthController {
    private final IUserService userService;
    
    public static User currentUser = null;

    public AuthController(IUserService userService) {
        this.userService = userService;
    }

    public boolean handleLogin(Component parent, String username, String password) {
        try {
            if (username.trim().isEmpty() || password.trim().isEmpty()) {
                throw new AppException(MessageConstant.ERR_EMPTY_FIELD);
            }

            User user = userService.login(username, password);
            currentUser = user;
            
            JOptionPane.showMessageDialog(parent, MessageConstant.MSG_LOGIN_SUCCESS);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public boolean handleRegister(Component parent, String username, String password, 
                                  String fullName, String email, String schoolCode, Role role) {
        try {
            User newUser = new User(0, username, password, fullName, email, schoolCode, role, null);
            
            userService.register(newUser);
            
            JOptionPane.showMessageDialog(parent, MessageConstant.MSG_REGISTER_SUCCESS);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
    
    public boolean handleLogout(Component parent) {
        try {
            int confirm = JOptionPane.showConfirmDialog(
                parent, 
                MessageConstant.MSG_LOGOUT_CONFIRM, 
                "Xác nhận", 
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                currentUser = null;
                JOptionPane.showMessageDialog(parent, MessageConstant.MSG_LOGOUT_SUCCESS);
                return true;
            }
            return false;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public void register(User user) {
        try {
            userService.register(user);
            JOptionPane.showMessageDialog(null, "Đăng ký tài khoản thành công!");
        } catch (AppException e) {
            UIExceptionHandler.handleError(null, e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Có lỗi xảy ra trong quá trình đăng ký.");
            e.printStackTrace();
        }
    }

    /**
     * Chức năng xử lý đổi mật khẩu tài khoản người dùng
     */
    public boolean handleChangePassword(Component parent, String username, String currentPassword, String newPassword) {
        try {
            // Gọi xuống tầng Service xử lý kiểm tra & ghi đè mật khẩu mới
            userService.changePassword(username, currentPassword, newPassword);
            
            // Cập nhật lại đối tượng Session bộ nhớ nếu là tài khoản hiện tại
            if (currentUser != null && currentUser.getUsername().equals(username)) {
                currentUser.setPassword(newPassword);
            }
            
            JOptionPane.showMessageDialog(parent, "Đổi mật khẩu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } catch (Exception e) {
            // Tự động bắt lỗi từ Service ném lên (Mật khẩu hiện tại không đúng) qua UIExceptionHandler tập trung
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
}