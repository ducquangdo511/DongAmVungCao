package main.dao;

import main.model.Campaign.CampaignStatus;
import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.Campaign.Campaign;
import main.util.FileContext;
import java.util.ArrayList;
import java.util.List;

public class CampaignDAO {
    private static final String FILE_NAME = "campaigns.dat";

    public List<Campaign> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public Campaign findById(int id) {
        List<Campaign> campaigns = getAll();
        for (Campaign c : campaigns) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // --- HÀM TÙY CHỈNH: Lọc chiến dịch theo trạng thái ---
    public List<Campaign> findByStatus(CampaignStatus status) {
        List<Campaign> campaigns = getAll();
        List<Campaign> result = new ArrayList<>();
        for (Campaign c : campaigns) {
            if (c.getStatus() == status) {
                result.add(c);
            }
        }
        return result;
    }

    public void save(Campaign newCampaign) {
        List<Campaign> campaigns = getAll();

        // Tự động tăng ID
        int maxId = 0;
        for (Campaign c : campaigns) {
            if (c.getId() > maxId) maxId = c.getId();
        }
        newCampaign.setId(maxId + 1);

        campaigns.add(newCampaign);
        FileContext.writeToFile(FILE_NAME, campaigns);
    }

    public void update(Campaign updatedCampaign) {
        List<Campaign> campaigns = getAll();
        boolean isFound = false;

        for (int i = 0; i < campaigns.size(); i++) {
            if (campaigns.get(i).getId() == updatedCampaign.getId()) {
                campaigns.set(i, updatedCampaign);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_CAMPAIGN_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, campaigns);
    }

    public void delete(int id) {
        List<Campaign> campaigns = getAll();
        boolean removed = campaigns.removeIf(c -> c.getId() == id);

        if (!removed) {
            throw new AppException(MessageConstant.ERR_CAMPAIGN_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, campaigns);
    }
}
