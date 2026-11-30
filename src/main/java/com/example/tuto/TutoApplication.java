package com.example.tuto;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;

@SpringBootApplication
public class TutoApplication implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public TutoApplication(CategoryRepository categoryRepository, ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(TutoApplication.class, args);
    }

    @Override
    public void run(String... strings) {
        categoryRepository.save( new Category("Smartphone"));
        articleRepository.save( new Article("GalaxyS42", "Samsung", 1000));
    }

}
