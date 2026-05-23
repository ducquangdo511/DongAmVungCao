package main.model.Campaign;

import main.constant.MessageConstant;
import main.exception.AppException;

public enum CampaignStatus {
    DANG_GAY_QUY("Đang gây quỹ"),
    DANG_GIAI_NGAN("Đang giải ngân"),
    HOAN_THANH("Hoàn thành"),
    DA_HUY("Đã hủy");

    private final String displayName;

    CampaignStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static CampaignStatus fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_STATUS_NULL);
        }
        for (CampaignStatus status : CampaignStatus.values()) {
            if (status.name().equalsIgnoreCase(text.trim()) || 
                status.getDisplayName().equalsIgnoreCase(text.trim())) {
                return status;
            }
        }
        throw new AppException(MessageConstant.ERR_STATUS_INVALID + text);
    }
}
