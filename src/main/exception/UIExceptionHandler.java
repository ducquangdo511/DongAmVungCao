package main.exception;

import javax.swing.JOptionPane;
import java.awt.Component;
import main.constant.MessageConstant;

public class UIExceptionHandler {
    public static void handleError(Component parent, Exception e) {
        
        // 1. Khởi tạo giá trị mặc định cho lỗi hệ thống
        String title = MessageConstant.TITLE_ERROR;
        String message = (e.getMessage() != null && !e.getMessage().isEmpty()) 
                         ? e.getMessage() 
                         : MessageConstant.ERR_SYSTEM;
        int messageType = JOptionPane.ERROR_MESSAGE;

        // 2. Phân loại ngoại lệ để gán Tiêu đề và Icon phù hợp
        if (e instanceof AuthException) {
            // Lỗi xác thực: Dùng tiêu đề Cảnh báo và Icon Warning
            title = MessageConstant.TITLE_WARNING;
            messageType = JOptionPane.WARNING_MESSAGE;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_LOGIN_FAIL;
            }
            
        } else if (e instanceof DatabaseException) {
            // Lỗi cơ sở dữ liệu: Dùng tiêu đề Lỗi và Icon Error
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_DB_CONNECTION;
            }
            
        } else if (e instanceof NetworkException) {
            // Lỗi mạng: Dùng tiêu đề Lỗi
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_DB_CONNECTION; // Hoặc dùng ERR_SYSTEM nếu không có hằng số mạng riêng
            }
            
        } else if (e instanceof AppException) {
            // Lỗi ứng dụng chung
            title = MessageConstant.TITLE_ERROR;
            
            if (e.getMessage() == null) {
                message = MessageConstant.ERR_SYSTEM;
            }
        }

        // 3. Ghi log ra Console để hỗ trợ lập trình viên kiểm tra lỗi gốc
        e.printStackTrace();

        // 4. Hiển thị hộp thoại (Pop-up)
        JOptionPane.showMessageDialog(
                parent, 
                message, 
                title, 
                messageType
        );
    }
}


