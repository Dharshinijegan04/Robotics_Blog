package com.example.blog.Config;
import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.blog.Model.Category;
import com.example.blog.Repository.CategoryRepository;

@Component
public class DataInitializer {

    @Autowired
    private CategoryRepository categoryRepository;

    @PostConstruct
    public void init() {
        if(categoryRepository.count() == 0) {
            Category cat1 = new Category();
            cat1.setName("Technology");
            categoryRepository.save(cat1);

            Category cat2 = new Category();
            cat2.setName("Lifestyle");
            categoryRepository.save(cat2);

            Category cat3 = new Category();
            cat3.setName("Education");
            categoryRepository.save(cat3);

            Category cat4 = new Category();
            cat4.setName("Health");
            categoryRepository.save(cat4);
        }
    }
}