package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;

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

    @Modifying
    @Transactional
    @Query("UPDATE Article a set a.description = :description ," +
            " a.brand = :brand ," +
            " a.name = :name," +
            " a.price = :price " +
            "WHERE a.id = :id")
    public void updateArticle(@Param("description") String description,
                              @Param("brand") String brand,
                              @Param("name") String name,
                              @Param("price") Double price,
                              @Param("id") long id);
    @Modifying
    @Transactional
    @Query(nativeQuery = true ,
            value = "INSERT INTO article(brand, description, name, category_id, price) " +
                    "Values(:brand, :description, :name, :category, :price)")
    public void insertArticle(@Param("brand") String brand,
                              @Param("description") String description,
                              @Param("name") String name,
                              @Param("category") long categoryId,
                              @Param("price")  double price);

    @Query(nativeQuery = true, value = "SELECT id FROM article WHERE name = :name LIMIT 1")
    public Long findArticleIdByName(@Param("name") String article);
}
