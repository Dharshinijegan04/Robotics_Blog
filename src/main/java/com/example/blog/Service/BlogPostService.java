package com.example.blog.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.blog.Model.BlogPost;
import com.example.blog.Repository.BlogPostRepository;

@Service
public class BlogPostService {

    @Autowired
    private BlogPostRepository blogPostRepository;

    public List<BlogPost> findAll() {
        return blogPostRepository.findAll();
    }

    // Changed to return BlogPost or null (unwrap Optional)
    public BlogPost findById(Long id) {
        return blogPostRepository.findById(id).orElse(null);
    }

    public BlogPost save(BlogPost post) {
        return blogPostRepository.save(post);
    }

    public void delete(Long id) {
        blogPostRepository.deleteById(id);
    }

    public List<BlogPost> findByCategory(String category) {
        return blogPostRepository.findByCategory_Name(category);
    }
}
