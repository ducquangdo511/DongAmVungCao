package main.dao;

import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.Donation.Donation;
import main.util.FileContext;

import java.util.ArrayList;
import java.util.List;

public class DonationDAO {
    private static final String FILE_NAME = "donations.dat";

    public List<Donation> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public Donation findById(int id) {
        List<Donation> donations = getAll();
        for (Donation d : donations) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    // --- Lọc tất cả lượt quyên góp của MỘT CHIẾN DỊCH ---
    public List<Donation> findByCampaignId(int campaignId) {
        List<Donation> donations = getAll();
        List<Donation> result = new ArrayList<>();
        for (Donation d : donations) {
            if (d.getCampaignId() == campaignId) result.add(d);
        }
        return result;
    }

    // --- Lọc tất cả lịch sử quyên góp của MỘT NGƯỜI DÙNG ---
    public List<Donation> findByUserId(int userId) {
        List<Donation> donations = getAll();
        List<Donation> result = new ArrayList<>();
        for (Donation d : donations) {
            if (d.getUserId() == userId) result.add(d);
        }
        return result;
    }

    public void save(Donation newDonation) {
        List<Donation> donations = getAll();
        
        int maxId = 0;
        for (Donation d : donations) {
            if (d.getId() > maxId) maxId = d.getId();
        }
        newDonation.setId(maxId + 1);

        donations.add(newDonation);
        FileContext.writeToFile(FILE_NAME, donations);
    }

    public void update(Donation updatedDonation) {
        List<Donation> donations = getAll();
        boolean isFound = false;

        for (int i = 0; i < donations.size(); i++) {
            if (donations.get(i).getId() == updatedDonation.getId()) {
                donations.set(i, updatedDonation);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_DONATION_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, donations);
    }
}
