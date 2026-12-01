package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    public List<Article> findByBrand(String brand);
    public List<Article> findByCategory(Category category);
    public List<Article> findByCategoryAndBrand(Category category, String brand);
    public List<Article> findbyBrandContains(String brand);
    public List<Article> findbyCategoryContains(String category);
    public List<Article> findByCategoryAndBrandContains(Category category, String brand);
    public List<Article> findByprice(Double price);
    public List<Article> findBypriceGreaterThan(Double price);
    public List<Article> findBypriceLessThan(Double price);
    public List<Article> findByBrandAndprice(String brand, Double price);
    public List<Article> findByCategoryAndprice(Category category, Double price);
    public List<Article> findByBrandAndpriceGreaterThan(String brand, Double price);
}
