package main.model.Campaign;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.Serializable;
import java.time.LocalDate;

public class Campaign implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String title;               // Tên chiến dịch
    private String description;         // Mô tả/Nội dung
    private double targetAmount;        // Số tiền mục tiêu (VNĐ)
    private double currentAmount;       // Số tiền đã quyên góp được hiện tại
    private LocalDate startDate;        // Ngày bắt đầu
    private LocalDate endDate;          // Ngày kết thúc dự kiến
    private CampaignStatus status;      // Trạng thái chiến dịch
    private int createdByUserId;        // ID của Admin/Volunteer tạo chiến dịch

    public Campaign() {
    }

    public Campaign(int id, String title, String description, double targetAmount, 
                    LocalDate startDate, LocalDate endDate, CampaignStatus status, int createdByUserId) {
        this.id = id;
        setTitle(title);
        this.description = description; 
        setTargetAmount(targetAmount);
        this.currentAmount = 0.0; // Khi mới tạo, số tiền quyên góp luôn là 0
        setDates(startDate, endDate);
        setStatus(status);
        this.createdByUserId = createdByUserId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_CAMPAIGN_TITLE_EMPTY);
        }
        this.title = title.trim();
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getTargetAmount() { return targetAmount; }
    public void setTargetAmount(double targetAmount) {
        if (targetAmount <= 0) {
            throw new AppException(MessageConstant.ERR_TARGET_AMOUNT_INVALID);
        }
        this.targetAmount = targetAmount;
    }

    public double getCurrentAmount() { return currentAmount; }
    public void setCurrentAmount(double currentAmount) { 
        this.currentAmount = currentAmount; 
    }

    public void addDonation(double amount) {
        if (amount > 0) {
            this.currentAmount += amount;
        }
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    public void setDates(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new AppException(MessageConstant.ERR_DATE_NULL);
        }
        if (endDate.isBefore(startDate)) {
            throw new AppException(MessageConstant.ERR_DATE_LOGIC);
        }
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public CampaignStatus getStatus() { return status; }
    public void setStatus(CampaignStatus status) {
        if (status == null) {
            throw new AppException(MessageConstant.ERR_STATUS_NULL);
        }
        this.status = status;
    }

    public int getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(int createdByUserId) { 
        this.createdByUserId = createdByUserId; 
    }

    public static String printTitle() {
        return String.format("%-5s | %-35s | %-15s | %-15s | %-12s | %-12s | %-15s", 
                "ID", "Tên chiến dịch", "Mục tiêu (VNĐ)", "Đã thu (VNĐ)", "Ngày BĐ", "Ngày KT", "Trạng thái");
    }

    public String printData() {
        String targetStr = String.format("%,.0f", targetAmount);
        String currentStr = String.format("%,.0f", currentAmount);
        
        return String.format("%-5d | %-35s | %-15s | %-15s | %-12s | %-12s | %-15s", 
                id, 
                (title.length() > 30 ? title.substring(0, 30) + "..." : title), // Cắt ngắn nếu tên quá dài
                targetStr, 
                currentStr, 
                startDate.toString(), 
                endDate.toString(), 
                status.getDisplayName());
    }
}
