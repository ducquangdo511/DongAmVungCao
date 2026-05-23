package main.controllers;

import main.model.Donation.DonationType;
import main.constant.MessageConstant;
import main.exception.AppException;
import main.exception.UIExceptionHandler;
import main.model.Donation.Donation;
import main.services.IDonationService;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.time.LocalDate;
import java.util.List;
import main.model.Donation.DonationStatus;

public class DonationController {
    
    public List<Donation> getAllDonations(Component parent) {
    try {
        return donationService.getAllDonations();
    } catch (Exception e) {
        UIExceptionHandler.handleError(parent, e);
        return null;
    }
}

    private final IDonationService donationService;

    public DonationController(IDonationService donationService) {
        this.donationService = donationService;
    }

    public boolean createDonation(Component parent, int userId, int campaignId, 
                                  String amountStr, DonationType type, String message) {
        try {
            // 1. Ép kiểu số tiền
            double amount;
            try {
                amount = Double.parseDouble(amountStr.replace(",", ""));
            } catch (NumberFormatException e) {
                throw new AppException(MessageConstant.ERR_NUMBER_FORMAT);
            }

            // 2. Khởi tạo đối tượng (Entity tự validate tiền > 0)
            Donation donation = new Donation(0, userId, campaignId, amount, 
                                            LocalDate.now(), type, DonationStatus.CHO_DUYET, message);
            donation.setDonorName(AuthController.currentUser.getFullName());

            // 3. Gọi Service để lưu (Trạng thái mặc định sẽ là CHO_DUYET)
            donationService.addDonation(donation);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_ADD_DONATION, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public boolean approveDonation(Component parent, int donationId) {
        try {
            // Xác nhận trước khi duyệt
            int confirm = JOptionPane.showConfirmDialog(parent, "Xác nhận đã nhận được tiền/quà cho lượt quyên góp này?", 
                                                       "Xác nhận duyệt", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return false;

            donationService.approveDonation(donationId);
            
            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_APPROVE_DONATION, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public boolean rejectDonation(Component parent, int donationId) {
        try {
            int confirm = JOptionPane.showConfirmDialog(parent, "Bạn có chắc chắn muốn từ chối lượt quyên góp này?", 
                                                       "Xác nhận từ chối", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) return false;

            donationService.rejectDonation(donationId);
            
            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_REJECT_DONATION, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public List<Donation> getDonationsByCampaign(Component parent, int campaignId) {
        try {
            return donationService.getDonationsByCampaign(campaignId);
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }

    public List<Donation> getMyDonations(Component parent, int userId) {
        try {
            return donationService.getDonationsByUser(userId);
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }
    public List<Donation> getDonationsByUser(Component parent, int userId) {
    try {
        return donationService.getDonationsByUser(userId);
    } catch (AppException e) {
        UIExceptionHandler.handleError(parent, e);
        return null;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(parent, "Lỗi khi tải dữ liệu quyên góp của người dùng!");
        e.printStackTrace();
        return null;
    }
}
}