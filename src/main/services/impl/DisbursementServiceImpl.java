package main.services.impl;

import main.constant.MessageConstant;
import main.dao.CampaignDAO;
import main.dao.DisbursementDAO;
import main.exception.AppException;
import main.model.Campaign.Campaign;
import main.model.Disbursement.Disbursement;
import main.services.IDisbursementService;
import java.util.List;

public class DisbursementServiceImpl implements IDisbursementService {
    private final DisbursementDAO disbursementDAO = new DisbursementDAO();
    private final CampaignDAO campaignDAO = new CampaignDAO();

    @Override
    public List<Disbursement> getAllDisbursements() {
        return disbursementDAO.getAll();
    }

    @Override
    public List<Disbursement> getByCampaign(int campaignId) {
        return disbursementDAO.findByCampaignId(campaignId);
    }

    @Override
    public void addDisbursement(Disbursement disbursement) {
        // 1. Kiểm tra quỹ của chiến dịch
        Campaign campaign = campaignDAO.findById(disbursement.getCampaignId());
        if (campaign == null) throw new AppException(MessageConstant.ERR_CAMPAIGN_NOT_FOUND);

        // 2. Logic "Gác cổng": Không cho chi quá số tiền đang có
        if (disbursement.getAmount() > campaign.getCurrentAmount()) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_EXCEED_FUND);
        }

        // 3. Thực hiện trừ tiền trong Campaign
        campaign.setCurrentAmount(campaign.getCurrentAmount() - disbursement.getAmount());
        
        // 4. Lưu cả 2 file
        campaignDAO.update(campaign);
        disbursementDAO.save(disbursement);
    }
}
