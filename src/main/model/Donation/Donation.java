package main.model.Donation;

import main.constant.MessageConstant;
import main.exception.AppException;

import java.io.Serializable;
import java.time.LocalDate;

public class Donation implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int userId;                 // ID người ủng hộ (Khóa ngoại)
    private String donorName;
    private int campaignId;             // ID chiến dịch (Khóa ngoại)
    private double amount;              // Số tiền ủng hộ
    private LocalDate donationDate;     // Ngày ủng hộ
    private DonationType type;          // TIEN hoặc QUA
    private DonationStatus status;      // CHO_DUYET, DA_NHAN, TU_CHOI
    private String message;             // Lời nhắn từ nhà hảo tâm
    

    public Donation() {
    }

    public Donation(int id, int userId, int campaignId, double amount, 
                    LocalDate donationDate, DonationType type, DonationStatus status, String message) {
        this.id = id;
        this.userId = userId;
        this.campaignId = campaignId;
        setAmount(amount);
        setDonationDate(donationDate);
        setType(type);
        setStatus(status);
        this.message = message;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getDonorName() { 
        // Đề phòng dữ liệu cũ bị null, nếu null thì hiển thị tạm ID
        return (donorName != null && !donorName.isEmpty()) ? donorName : "Người dùng " + userId; 
    }
    public void setDonorName(String donorName) { 
        this.donorName = donorName; 
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getCampaignId() { return campaignId; }
    public void setCampaignId(int campaignId) { this.campaignId = campaignId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new AppException(MessageConstant.ERR_DONATION_AMOUNT_INVALID);
        }
        this.amount = amount;
    }

    public LocalDate getDonationDate() { return donationDate; }
    public void setDonationDate(LocalDate donationDate) {
        if (donationDate == null) {
            throw new AppException(MessageConstant.ERR_DONATION_DATE_NULL);
        }
        this.donationDate = donationDate;
    }

    public DonationType getType() { return type; }
    public void setType(DonationType type) {
        if (type == null) {
            throw new AppException(MessageConstant.ERR_DONATION_TYPE_NULL);
        }
        this.type = type;
    }

    public DonationStatus getStatus() { return status; }
    public void setStatus(DonationStatus status) {
        if (status == null) {
            throw new AppException(MessageConstant.ERR_DONATION_STATUS_NULL);
        }
        this.status = status;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public static String printTitle() {
        return String.format("%-5s | %-10s | %-12s | %-15s | %-12s | %-12s | %-12s", 
                "ID", "User ID", "Campaign ID", "Số tiền (VNĐ)", "Ngày góp", "Loại", "Trạng thái");
    }

    public String printData() {
        String amountStr = String.format("%,.0f", amount);
        return String.format("%-5d | %-10d | %-12d | %-15s | %-12s | %-12s | %-12s", 
                id, userId, campaignId, amountStr, donationDate.toString(), 
                type.getDisplayName(), status.getDisplayName());
    }
}