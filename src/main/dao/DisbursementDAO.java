package main.dao;

import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.Disbursement.Disbursement;
import main.util.FileContext;

import java.util.ArrayList;
import java.util.List;

public class DisbursementDAO {
    private static final String FILE_NAME = "disbursements.dat";

    public List<Disbursement> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public Disbursement findById(int id) {
        List<Disbursement> disbursements = getAll();
        for (Disbursement d : disbursements) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    // --- Lọc danh sách giải ngân theo ID Chiến dịch ---
    public List<Disbursement> findByCampaignId(int campaignId) {
        List<Disbursement> disbursements = getAll();
        List<Disbursement> result = new ArrayList<>();
        for (Disbursement d : disbursements) {
            if (d.getCampaignId() == campaignId) {
                result.add(d);
            }
        }
        return result;
    }

    public void save(Disbursement newDisbursement) {
        List<Disbursement> disbursements = getAll();

        // Tự động tăng ID
        int maxId = 0;
        for (Disbursement d : disbursements) {
            if (d.getId() > maxId) maxId = d.getId();
        }
        newDisbursement.setId(maxId + 1);

        disbursements.add(newDisbursement);
        FileContext.writeToFile(FILE_NAME, disbursements);
    }

    public void update(Disbursement updatedDisbursement) {
        List<Disbursement> disbursements = getAll();
        boolean isFound = false;

        for (int i = 0; i < disbursements.size(); i++) {
            if (disbursements.get(i).getId() == updatedDisbursement.getId()) {
                disbursements.set(i, updatedDisbursement);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, disbursements);
    }

    public void delete(int id) {
        List<Disbursement> disbursements = getAll();
        boolean removed = disbursements.removeIf(d -> d.getId() == id);

        if (!removed) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, disbursements);
    }
}