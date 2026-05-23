package main.model.Post;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.Serializable;
import java.time.LocalDate;

public class Post implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int campaignId;         // Bài viết thuộc về chiến dịch nào (Khóa ngoại)
    private int authorId;           // Người đăng bài (Khóa ngoại tham chiếu User)
    private String title;           // Tiêu đề bài viết
    private String content;         // Nội dung chi tiết
    private String imagePath;       // Đường dẫn ảnh đính kèm (Có thể null)
    private LocalDate createdAt;    // Ngày đăng bài
    private boolean isPublished;    // Trạng thái: true (Đã đăng), false (Bản nháp/Ẩn)

    public Post() {
    }

    public Post(int id, int campaignId, int authorId, String title, 
                String content, String imagePath, LocalDate createdAt, boolean isPublished) {
        this.id = id;
        this.campaignId = campaignId;
        this.authorId = authorId;
        setTitle(title);
        setContent(content);
        this.imagePath = imagePath;
        setCreatedAt(createdAt);
        this.isPublished = isPublished;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCampaignId() { return campaignId; }
    public void setCampaignId(int campaignId) { this.campaignId = campaignId; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_POST_TITLE_EMPTY);
        }
        this.title = title.trim();
    }

    public String getContent() { return content; }
    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_POST_CONTENT_EMPTY);
        }
        this.content = content.trim();
    }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) {
        if (createdAt == null) {
            throw new AppException(MessageConstant.ERR_POST_DATE_NULL);
        }
        this.createdAt = createdAt;
    }

    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }

    public static String printTitle() {
        return String.format("%-5s | %-12s | %-35s | %-15s | %-10s", 
                "ID", "ID Chiến dịch", "Tiêu đề bài viết", "Ngày đăng", "Trạng thái");
    }

    public String printData() {
        // Cắt ngắn tiêu đề nếu quá dài để bảng không vỡ
        String displayTitle = title.length() > 30 ? title.substring(0, 30) + "..." : title;
        String statusStr = isPublished ? "Đã đăng" : "Bản nháp";

        return String.format("%-5d | %-12d | %-35s | %-15s | %-10s", 
                id, campaignId, displayTitle, createdAt.toString(), statusStr);
    }
}
