package main.services;

import main.model.Disbursement.Disbursement;
import java.util.List;

public interface IDisbursementService {
    List<Disbursement> getAllDisbursements();
    List<Disbursement> getByCampaign(int campaignId);
    void addDisbursement(Disbursement disbursement);
}
