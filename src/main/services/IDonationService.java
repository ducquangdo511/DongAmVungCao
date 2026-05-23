package main.services;

import main.model.Donation.Donation;
import java.util.List;

public interface IDonationService {   
    List<Donation> getAllDonations();    
    List<Donation> getDonationsByCampaign(int campaignId);   
    List<Donation> getDonationsByUser(int userId);
    Donation getDonationById(int id);
    void addDonation(Donation donation);
    void approveDonation(int donationId);
    void rejectDonation(int donationId);
}
