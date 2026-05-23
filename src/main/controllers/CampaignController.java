package main.controllers;

import main.model.Campaign.CampaignStatus;
import main.constant.MessageConstant;
import main.exception.AppException;
import main.exception.UIExceptionHandler;
import main.model.Campaign.Campaign;
import main.services.ICampaignService;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CampaignController {

    private final ICampaignService campaignService;

    // Sử dụng Dependency Injection (Tiêm Service vào Controller)
    public CampaignController(ICampaignService campaignService) {
        this.campaignService = campaignService;
    }

    public List<Campaign> loadAllCampaigns(Component parent) {
        try {
            return campaignService.getAllCampaigns();
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }

    public boolean createCampaign(Component parent, String title, String description, 
                                  String targetAmountStr, String startDateStr, String endDateStr, int createdByUserId) {
        try {
            // 1. Ép kiểu dữ liệu Số tiền (Bỏ dấu phẩy nếu người dùng nhập dạng 5,000,000)
            double targetAmount;
            try {
                targetAmountStr = targetAmountStr.replace(",", "").trim();
                targetAmount = Double.parseDouble(targetAmountStr);
            } catch (NumberFormatException | NullPointerException e) {
                throw new AppException(MessageConstant.ERR_NUMBER_FORMAT);
            }

            // 2. Ép kiểu dữ liệu Ngày tháng (Định dạng chuẩn: yyyy-MM-dd)
            LocalDate startDate, endDate;
            try {
                startDate = LocalDate.parse(startDateStr.trim());
                endDate = LocalDate.parse(endDateStr.trim());
            } catch (DateTimeParseException | NullPointerException e) {
                throw new AppException(MessageConstant.ERR_DATE_FORMAT);
            }

            // 3. Khởi tạo đối tượng Campaign (Bản thân Entity sẽ tự Validate logic rỗng, logic ngày tháng)
            Campaign newCampaign = new Campaign(
                0, title, description, targetAmount, 
                startDate, endDate, CampaignStatus.DANG_GAY_QUY, createdByUserId
            );

            // 4. Gọi tầng Service để xử lý nghiệp vụ (Kiểm tra trùng tên, lưu file...)
            campaignService.addCampaign(newCampaign);

            // 5. Hiển thị thông báo thành công
            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_CREATE_CAMPAIGN, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            // Mọi Exception ném ra từ Entity, Controller hay Service đều được túm gọn ở đây
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public boolean changeCampaignStatus(Component parent, int campaignId, CampaignStatus newStatus) {
        try {
            if (newStatus == null) {
                throw new AppException("Vui lòng chọn trạng thái mới.");
            }

            campaignService.updateStatus(campaignId, newStatus);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_UPDATE_STATUS, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
    
    public boolean updateCampaign(Component parent, Campaign existingCampaign, String title, String description, 
                              String targetAmountStr, String startDateStr, String endDateStr) {
    try {
        // 1. Xử lý ép kiểu dữ liệu tiền
        double targetAmount;
        try {
            targetAmountStr = targetAmountStr.replace(",", "").trim();
            targetAmount = Double.parseDouble(targetAmountStr);
        } catch (NumberFormatException | NullPointerException e) {
            throw new AppException(MessageConstant.ERR_NUMBER_FORMAT);
        }

        // 2. Xử lý ép kiểu ngày tháng
        LocalDate startDate, endDate;
        try {
            startDate = LocalDate.parse(startDateStr.trim());
            endDate = LocalDate.parse(endDateStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new AppException(MessageConstant.ERR_DATE_FORMAT);
        }

        // 3. Sử dụng các Setter của Model để cập nhật (Dữ liệu currentAmount và Status được bảo toàn)
        existingCampaign.setTitle(title);
        existingCampaign.setDescription(description);
        existingCampaign.setTargetAmount(targetAmount);
        existingCampaign.setDates(startDate, endDate);
        // Lưu ý: không set lại currentAmount hay Status ở đây

        // 4. Gọi Service để đẩy dữ liệu xuống DB/File
        // Giả định ICampaignService có phương thức updateCampaign(Campaign c)
        campaignService.updateCampaign(existingCampaign);

        JOptionPane.showMessageDialog(parent, "Cập nhật chiến dịch thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        return true;

    } catch (Exception e) {
        UIExceptionHandler.handleError(parent, e);
        return false;
    }
}

    public boolean deleteCampaign(Component parent, int campaignId) {
        try {
            // Bước quan trọng: Hỏi xác nhận người dùng trước khi xóa thực sự
            int confirm = JOptionPane.showConfirmDialog(
                parent, 
                "Bạn có chắc chắn muốn xóa chiến dịch này không?\nHành động này không thể hoàn tác.", 
                "Xác nhận xóa", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            // Nếu người dùng chọn "No" hoặc tắt popup
            if (confirm != JOptionPane.YES_OPTION) {
                return false; 
            }

            // Tiến hành xóa qua Service
            campaignService.deleteCampaign(campaignId);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_DELETE_CAMPAIGN, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
}