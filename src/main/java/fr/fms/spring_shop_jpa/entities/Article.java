package fr.fms.spring_shop_jpa.entities;
import jakarta.persistence.*;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String brand;

    private double price;

    private String description;

    @ManyToOne
    private Category category;

    public Article() {
    }
    public Article(String name, String brand, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", name=" + name + '\'' +
                ", brand=" + brand + '\'' +
                ", price=" + price + '\'' +
                ", category=" + category + '\'' +
                '}';
    }
}
