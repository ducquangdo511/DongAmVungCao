package main.controllers;

import main.constant.MessageConstant;
import main.exception.UIExceptionHandler;
import main.model.Post.Post;
import main.services.IPostService;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.time.LocalDate;
import java.util.List;

public class PostController {
    private final IPostService postService;

    public PostController(IPostService postService) {
        this.postService = postService;
    }

    public boolean createPost(Component parent, int campaignId, int authorId, 
                              String title, String content, String imagePath, boolean isPublished) {
        try {
            Post post = new Post(0, campaignId, authorId, title, content, imagePath, LocalDate.now(), isPublished);
            postService.addPost(post);
            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_ADD_POST);
            return true;
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public List<Post> loadAllPosts(Component parent) {
        try {
            return postService.getAllPosts();
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }
    public boolean deletePost(Component parent, int id) {
    try {
        postService.deletePost(id); // Gọi xuống service để xóa trong DB/File
        JOptionPane.showMessageDialog(parent, "Xóa bài viết thành công!");
        return true;
    } catch (Exception e) {
        UIExceptionHandler.handleError(parent, e);
        return false;
    }
}
}