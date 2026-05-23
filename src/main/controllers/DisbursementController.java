package main.controllers;

import main.constant.MessageConstant;
import main.exception.UIExceptionHandler;
import main.model.Disbursement.Disbursement;
import main.services.IDisbursementService;

import javax.swing.JOptionPane;
import java.awt.Component;
import java.time.LocalDate;
import java.util.List;

public class DisbursementController {
    private final IDisbursementService disbursementService;

    public DisbursementController(IDisbursementService disbursementService) {
        this.disbursementService = disbursementService;
    }

    public boolean createDisbursement(Component parent, int campaignId, String stageName, 
                                      String amountStr, String dateStr, String evidence) {
        try {
            double amount = Double.parseDouble(amountStr.replace(",", ""));
            LocalDate date = LocalDate.parse(dateStr);

            Disbursement d = new Disbursement(0, campaignId, stageName, amount, date, evidence, "");
            disbursementService.addDisbursement(d);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_ADD_DISBURSEMENT);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public List<Disbursement> loadDisbursements(Component parent) {
        try {
            return disbursementService.getAllDisbursements();
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }
}
