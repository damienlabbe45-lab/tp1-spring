package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    public List<Article> findByBrand(String brand);
    public List<Article> findByCategory(Category category);
    public List<Article> findByCategoryAndBrand(Category category, String brand);
    public List<Article> findByBrandContains(String brand);
    public List<Article> findByCategoryNameContains(String category);
    public List<Article> findByCategoryNameAndBrandContains(String category, String brand);
    public List<Article> findByPrice(Double price);
    public List<Article> findByPriceGreaterThan(Double price);
    public List<Article> findByPriceLessThan(Double price);
    public List<Article> findByBrandAndPrice(String brand, Double price);
    public List<Article> findByCategoryAndPrice(Category category, Double price);
    public List<Article> findByBrandAndPriceGreaterThan(String brand, Double price);
    public Article findById(long id);
    public Article findFirstByBrand(String brand);
    public List<Article> findAll();
    @Query("SELECT a FROM Article a")
    public List<Article> getAll();
    @Query("SELECT a FROM Article a WHERE a.brand like %:value% OR a.description like %:value%")
    public List<Article> findByBrandContainsOrDescriptionContains(@Param("value") String value);
    public void deleteById(long id);
    public void updateArticleById(Article article);
}
