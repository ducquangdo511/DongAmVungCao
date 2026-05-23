package main.services.impl;

import main.model.Campaign.CampaignStatus;
import main.constant.MessageConstant;
import main.dao.CampaignDAO;
import main.exception.AppException;
import main.model.Campaign.Campaign;
import main.services.ICampaignService;
import java.util.List;
import main.dao.DisbursementDAO;
import main.dao.DonationDAO;
import main.model.Donation.DonationStatus;

public class CampaignServiceImpl implements ICampaignService {

    private final CampaignDAO campaignDAO;

    public CampaignServiceImpl() {
        this.campaignDAO = new CampaignDAO();
    }

    @Override
    public List<Campaign> getAllCampaigns() {
        return campaignDAO.getAll();
    }

    @Override
    public Campaign getCampaignById(int id) {
        Campaign campaign = campaignDAO.findById(id);
        if (campaign == null) {
            throw new AppException(MessageConstant.ERR_CAMPAIGN_NOT_FOUND);
        }
        return campaign;
    }

    @Override
    public List<Campaign> getCampaignsByStatus(CampaignStatus status) {
        return campaignDAO.findByStatus(status);
    }

    @Override
    public void addCampaign(Campaign campaign) {
        // Logic kiểm tra trùng tên chiến dịch (Business Rule)
        List<Campaign> all = campaignDAO.getAll();
        for (Campaign c : all) {
            if (c.getTitle().equalsIgnoreCase(campaign.getTitle().trim())) {
                throw new AppException(MessageConstant.ERR_CAMPAIGN_EXISTS);
            }
        }
        
        // Mặc định khi tạo mới là 0 VNĐ
        campaign.setCurrentAmount(0);
        
        campaignDAO.save(campaign);
    }

    @Override
    public void updateCampaign(Campaign campaign) {
        // Đảm bảo chiến dịch tồn tại trước khi cập nhật
        getCampaignById(campaign.getId());
        campaignDAO.update(campaign);
    }

    @Override
    public void deleteCampaign(int id) {
        campaignDAO.delete(id);
    }

    @Override
    public void updateStatus(int id, CampaignStatus status) {
        Campaign campaign = getCampaignById(id);
        campaign.setStatus(status);
        campaignDAO.update(campaign);
    }
    @Override
    public double getTotalRaised() {
        return new DonationDAO().getAll().stream()
            .filter(d -> d.getStatus() == DonationStatus.DA_NHAN)
            .mapToDouble(d -> d.getAmount())
            .sum();
    }

    @Override
    public double getTotalDisbursed() {
        return new DisbursementDAO().getAll().stream()
            .mapToDouble(d -> d.getAmount())
            .sum();
    }

    @Override
    public int getTotalDonationCount() {
        return new DonationDAO().getAll().size();
    }
}
