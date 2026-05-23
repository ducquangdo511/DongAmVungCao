package main.dao;

import main.constant.MessageConstant;
import main.exception.AppException;
import main.model.Post.Post;
import main.util.FileContext;

import java.util.ArrayList;
import java.util.List;

public class PostDAO {
    private static final String FILE_NAME = "posts.dat";

    public List<Post> getAll() {
        return FileContext.readFromFile(FILE_NAME);
    }

    public Post findById(int id) {
        List<Post> posts = getAll();
        for (Post p : posts) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // --- Lấy TẤT CẢ bài viết của một chiến dịch (Dành cho Admin quản lý) ---
    public List<Post> findByCampaignId(int campaignId) {
        List<Post> posts = getAll();
        List<Post> result = new ArrayList<>();
        for (Post p : posts) {
            if (p.getCampaignId() == campaignId) {
                result.add(p);
            }
        }
        return result;
    }

    // --- Chỉ lấy những bài viết ĐÃ XUẤT BẢN của một chiến dịch (Dành cho người dùng xem) ---
    public List<Post> findPublishedByCampaignId(int campaignId) {
        List<Post> posts = getAll();
        List<Post> result = new ArrayList<>();
        for (Post p : posts) {
            if (p.getCampaignId() == campaignId && p.isPublished()) {
                result.add(p);
            }
        }
        return result;
    }

    public void save(Post newPost) {
        List<Post> posts = getAll();

        int maxId = 0;
        for (Post p : posts) {
            if (p.getId() > maxId) maxId = p.getId();
        }
        newPost.setId(maxId + 1);

        posts.add(newPost);
        FileContext.writeToFile(FILE_NAME, posts);
    }

    public void update(Post updatedPost) {
        List<Post> posts = getAll();
        boolean isFound = false;

        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId() == updatedPost.getId()) {
                posts.set(i, updatedPost);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            throw new AppException(MessageConstant.ERR_POST_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, posts);
    }

    public void delete(int id) {
        List<Post> posts = getAll();
        boolean removed = posts.removeIf(p -> p.getId() == id);

        if (!removed) {
            throw new AppException(MessageConstant.ERR_POST_NOT_FOUND);
        }

        FileContext.writeToFile(FILE_NAME, posts);
    }
}
