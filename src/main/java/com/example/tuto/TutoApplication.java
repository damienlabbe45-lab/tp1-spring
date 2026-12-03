package com.example.tuto;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import utils.PaginatorApp;
import utils.ScannerUtils;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "fr.fms.spring_shop_jpa.dao")
@EntityScan(basePackages = "fr.fms.spring_shop_jpa.entities")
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
    @NullMarked
    public void run(String... strings) {
        Category smartphone = categoryRepository.save(new Category("Smartphone"));
        Category tablet =  categoryRepository.save(new Category("Tablette"));
        Category PC =  categoryRepository.save(new Category("PC"));

        articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
        articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 2000, smartphone));
        articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
        articleRepository.save(new Article("ePad", "Apple", 99.99, tablet));
        articleRepository.save(new Article("R510", "Asus", 2000, PC));
        articleRepository.save(new Article("F2200X", "MSI", 1000, PC));
        DisplayHelper.printItems(articleRepository.findById(2L));
        DisplayHelper.printItems(articleRepository.findFirstByBrand("Apple"));
        DisplayHelper.printList(articleRepository.findAll());
        DisplayHelper.printList(articleRepository.getAll());
        DisplayHelper.printList(articleRepository.findByBrandContainsOrDescriptionContains("A"));
        ScannerUtils.getInstance();
        new PaginatorApp(5).navigate(articleRepository::findAll);
        new ConsoleRouter(articleRepository, categoryRepository);
    }

}
