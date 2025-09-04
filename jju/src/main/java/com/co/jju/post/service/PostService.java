package com.co.jju.post.service;

import com.co.jju.post.entity.Post;

import java.util.List;

public interface PostService {
    Post savePost(Post post);
    List<Post> getAllPosts();

    public Post getPostById(Long id);
    Post updatePost(Long id, Post updated);
    void deletePost(Long id);
}

