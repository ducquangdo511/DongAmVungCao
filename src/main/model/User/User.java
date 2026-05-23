package main.model.User;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.Serializable;
import java.util.regex.Pattern;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String schoolCode;
    private Role role;
    private String avatarPath;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    public User() {
    }

    public User(int id, String username, String password, String fullName, 
                String email, String schoolCode, Role role, String avatarPath) {
        this.id = id;
        setUsername(username); // Gọi setter để tận dụng logic validate
        setPassword(password);
        setFullName(fullName);
        setEmail(email);
        this.schoolCode = schoolCode;
        setRole(role);
        this.avatarPath = avatarPath;
    }

    // --- GETTER & SETTER KÈM VALIDATE ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_USERNAME_EMPTY);
        }
        this.username = username.trim();
    }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new AppException(MessageConstant.ERR_PASSWORD_WEAK);
        }
        this.password = password;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_FULLNAME_EMPTY);
        }
        this.fullName = fullName.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new AppException(MessageConstant.ERR_EMAIL_INVALID);
        }
        this.email = email;
    }

    public String getSchoolCode() { return schoolCode; }
    public void setSchoolCode(String schoolCode) { 
        this.schoolCode = schoolCode; 
    }

    public Role getRole() { return role; }
    public void setRole(Role role) {
        if (role == null) {
            throw new AppException(MessageConstant.ERR_ROLE_NULL);
        }
        this.role = role;
    }

    public String getAvatarPath() { return avatarPath; }
    public void setAvatarPath(String avatarPath) { 
        this.avatarPath = avatarPath; 
    }

    public static String printTitle() {
        return String.format("%-5s | %-15s | %-25s | %-30s | %-15s | %-10s", 
                "ID", "Tên đăng nhập", "Họ và tên", "Email", "Mã SV/GV", "Vai trò");
    }

    public String printData() {
        String displaySchoolCode = (schoolCode != null && !schoolCode.isEmpty()) ? schoolCode : "N/A";

        return String.format("%-5d | %-15s | %-25s | %-30s | %-15s | %-10s", 
                id, username, fullName, email, displaySchoolCode, role);
    }
}
