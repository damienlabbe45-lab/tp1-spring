package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    public List<Category> readAllByOrderByNameAsc();
    public List<Category> readAllByOrderByNameDesc();
    public Category findById(long id);

    @Query(nativeQuery = true, value = "SELECT id FROM category WHERE name = :name LIMIT 1")
    public Long findCategoryIdByName(@Param("name") String name);

    public void deleteById(long id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE category SET name = :name WHERE id = :id")
    public void UpdateCategoryById(@Param("id") long id, @Param("name") String name);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT INTO category(name) VALUES(:name)")
    public void insertCategory(@Param("name" )String name);

    public Category findCategoryByName(String name);
}
