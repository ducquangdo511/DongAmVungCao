package main.services;

import main.model.Post.Post;
import java.util.List;

public interface IPostService {
    List<Post> getAllPosts();
    List<Post> getPostsByCampaign(int campaignId);
    void addPost(Post post);
    void updatePost(Post post);
    void deletePost(int id);
}
