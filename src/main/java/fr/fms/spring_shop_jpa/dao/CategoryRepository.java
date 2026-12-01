package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    public List<Category> readAllByOrderByNameAsc();
    public List<Category> readAllByOrderByNameDesc();
    public Category findById(long id);
}
