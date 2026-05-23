package main.services;

import main.model.Campaign.CampaignStatus;
import main.model.Campaign.Campaign;
import java.util.List;

public interface ICampaignService {    
    List<Campaign> getAllCampaigns();    
    Campaign getCampaignById(int id); 
    List<Campaign> getCampaignsByStatus(CampaignStatus status);
    void addCampaign(Campaign campaign);
    void updateCampaign(Campaign campaign);
    void deleteCampaign(int id);
    void updateStatus(int id, CampaignStatus status);
    double getTotalRaised();
    double getTotalDisbursed();
    int getTotalDonationCount();
}
