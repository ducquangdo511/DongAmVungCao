package main.model.Donation;

public enum DonationType {
    TIEN("Tiền mặt"),
    QUA("Nhu yếu phẩm / Quà");

    private final String displayName;
    DonationType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}