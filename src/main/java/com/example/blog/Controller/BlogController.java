package com.example.blog.Controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import com.example.blog.Model.BlogPost;
import com.example.blog.Model.Category;
import com.example.blog.Service.BlogPostService;
import com.example.blog.Service.CategoryService;

@Controller
public class BlogController {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private BlogPostService blogPostService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String viewHome(Model model) {
        model.addAttribute("posts", blogPostService.findAll());
        return "index";
    }

    @GetMapping("/posts/new")
    public String newPostForm(Model model) {
        model.addAttribute("post", new BlogPost());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "post_form";
    }

    @PostMapping("/posts/save")
    public String savePost(@ModelAttribute BlogPost post,
                           @RequestParam("category") Long categoryId,
                           @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Category category = categoryService.findById(categoryId);
        post.setCategory(category);

        if (!imageFile.isEmpty()) {
            String filename = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR, filename);
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, imageFile.getBytes());
            post.setImageFilename(filename);
        }
        blogPostService.save(post);
        return "redirect:/thank-you";
    }

    @GetMapping("/thank-you")
    public String thankYouPage() {
        return "thank-you";
    }

    @GetMapping("/posts/{id}")
    public String viewPost(@PathVariable Long id, Model model) {
        BlogPost post = blogPostService.findById(id);
        if (post == null) {
            return "redirect:/";
        }
        model.addAttribute("post", post);
        return "view_post";
    }

    @GetMapping("/posts/edit/{id}")
    public String editPostForm(@PathVariable Long id, Model model) {
        BlogPost post = blogPostService.findById(id);
        if (post == null) {
            return "redirect:/";
        }
        model.addAttribute("post", post);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "edit_post";
    }

    @PostMapping("/posts/update/{id}")
    public String updatePost(@PathVariable Long id,
                             @ModelAttribute BlogPost post,
                             @RequestParam("category") Long categoryId,
                             @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        BlogPost existing = blogPostService.findById(id);
        if (existing == null) {
            return "redirect:/";
        }

        existing.setTitle(post.getTitle());
        existing.setContent(post.getContent());

        Category category = categoryService.findById(categoryId);
        existing.setCategory(category);

        if (!imageFile.isEmpty()) {
            String filename = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR, filename);
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, imageFile.getBytes());
            existing.setImageFilename(filename);
        }
        blogPostService.save(existing);
        return "redirect:/";
    }

    @GetMapping("/posts/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        blogPostService.delete(id);
        return "redirect:/";
    }
}