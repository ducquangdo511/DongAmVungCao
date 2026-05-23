package main.model.Donation;

public enum DonationStatus {
    CHO_DUYET("Chờ duyệt"),
    DA_NHAN("Đã nhận"),
    TU_CHOI("Từ chối");

    private final String displayName;
    DonationStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
