package main.services.impl;

import main.dao.PostDAO;
import main.model.Post.Post;
import main.services.IPostService;
import java.util.List;

public class PostServiceImpl implements IPostService {
    private final PostDAO postDAO = new PostDAO();

    @Override
    public List<Post> getAllPosts() {
        return postDAO.getAll();
    }

    @Override
    public List<Post> getPostsByCampaign(int campaignId) {
        return postDAO.findByCampaignId(campaignId);
    }

    @Override
    public void addPost(Post post) {
        postDAO.save(post);
    }

    @Override
    public void updatePost(Post post) {
        postDAO.update(post);
    }

    @Override
    public void deletePost(int id) {
        postDAO.delete(id);
    }
}
