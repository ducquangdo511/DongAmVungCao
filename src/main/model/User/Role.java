package main.model.User;

import main.constant.MessageConstant;
import main.exception.AppException;

public enum Role {
    ADMIN("Quản trị viên"),
    STUDENT("Sinh viên"),
    LECTURER("Giảng viên");

    private final String displayName;

    // Constructor của Enum
    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Role fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_ROLE_NULL);
        }
        
        for (Role role : Role.values()) {
            if (role.name().equalsIgnoreCase(text.trim()) || 
                role.getDisplayName().equalsIgnoreCase(text.trim())) {
                return role;
            }
        }
        throw new AppException(MessageConstant.ERR_ROLE_INVALID + text);
    }
}