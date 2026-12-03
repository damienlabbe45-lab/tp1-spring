package com.example.tuto;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Category;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import utils.PaginatorApp;
import utils.ScannerUtils;

public class ConsoleRouter {
    private record MenuOption(String label, Runnable action) {}

    private final Map<String, MenuOption> routes = new LinkedHashMap<>();

    public ConsoleRouter(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        AtomicBoolean running = new AtomicBoolean(true);

        // --- ARTICLES : LECTURE & RECHERCHE ---
        routes.put("1", new MenuOption("Articles - Lister tous (findAll)",
                () -> DisplayHelper.printList(articleRepo.findAll())));

        routes.put("2", new MenuOption("Articles - Lister tous via @Query (getAll)",
                () -> DisplayHelper.printList(articleRepo.getAll())));

        routes.put("3", new MenuOption("Articles - Navigation paginée", () -> {
            int pageSize = (int) ScannerUtils.getLong("Taille de page : ");
            consumeLine();
            new PaginatorApp(pageSize).navigate(articleRepo::findAll);
        }));

        routes.put("4", new MenuOption("Articles - Rechercher par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article : ");
            consumeLine();
            DisplayHelper.printItems(articleRepo.findById(id));
        }));

        routes.put("5", new MenuOption("Articles - Rechercher par marque exacte", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            DisplayHelper.printList(articleRepo.findByBrand(brand));
        }));

        routes.put("6", new MenuOption("Articles - Premier article par marque", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            DisplayHelper.printItems(articleRepo.findFirstByBrand(brand));
        }));

        routes.put("7", new MenuOption("Articles - Rechercher par marque (contient)", () -> {
            String brandPart = ScannerUtils.getString("Extrait de marque : ");
            DisplayHelper.printList(articleRepo.findByBrandContains(brandPart));
        }));

        routes.put("8", new MenuOption("Articles - Rechercher par catégorie (ID)", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                DisplayHelper.printList(articleRepo.findByCategory(category));
            }
        }));

        routes.put("9", new MenuOption("Articles - Rechercher par catégorie (ID) et marque", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                String brand = ScannerUtils.getString("Marque : ");
                DisplayHelper.printList(articleRepo.findByCategoryAndBrand(category, brand));
            }
        }));

        routes.put("10", new MenuOption("Articles - Rechercher par nom de catégorie (contient)", () -> {
            String catPart = ScannerUtils.getString("Extrait nom catégorie : ");
            DisplayHelper.printList(articleRepo.findByCategoryNameContains(catPart));
        }));

        routes.put("11", new MenuOption("Articles - Catégorie (contient) et marque (contient)", () -> {
            String catPart = ScannerUtils.getString("Extrait nom catégorie : ");
            String brandPart = ScannerUtils.getString("Extrait de marque : ");
            DisplayHelper.printList(articleRepo.findByCategoryNameAndBrandContains(catPart, brandPart));
        }));

        routes.put("12", new MenuOption("Articles - Rechercher par prix exact", () -> {
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPrice(price));
        }));

        routes.put("13", new MenuOption("Articles - Prix supérieur à", () -> {
            double price = ScannerUtils.getDouble("Prix minimum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPriceGreaterThan(price));
        }));

        routes.put("14", new MenuOption("Articles - Prix inférieur à", () -> {
            double price = ScannerUtils.getDouble("Prix maximum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPriceLessThan(price));
        }));

        routes.put("15", new MenuOption("Articles - Marque et prix exact", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByBrandAndPrice(brand, price));
        }));

        routes.put("16", new MenuOption("Articles - Catégorie (ID) et prix exact", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                double price = ScannerUtils.getDouble("Prix : ");
                consumeLine();
                DisplayHelper.printList(articleRepo.findByCategoryAndPrice(category, price));
            }
        }));

        routes.put("17", new MenuOption("Articles - Marque et prix supérieur à", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            double price = ScannerUtils.getDouble("Prix minimum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByBrandAndPriceGreaterThan(brand, price));
        }));

        routes.put("18", new MenuOption("Articles - Recherche marque ou description", () -> {
            String value = ScannerUtils.getString("Mot-clé : ");
            DisplayHelper.printList(articleRepo.findByBrandContainsOrDescriptionContains(value));
        }));

        routes.put("19", new MenuOption("Articles - Trouver ID par nom", () -> {
            String name = ScannerUtils.getString("Nom de l'article : ");
            DisplayHelper.printItems(articleRepo.findArticleIdByName(name));
        }));

        // --- ARTICLES : ÉCRITURE & SUPPRESSION ---
        routes.put("20", new MenuOption("Articles - Insérer un article", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            String description = ScannerUtils.getString("Description : ");
            String name = ScannerUtils.getString("Nom : ");
            long categoryId = ScannerUtils.getLong("ID catégorie : ");
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            articleRepo.insertArticle(brand, description, name, categoryId, price);
            System.out.println("Article inséré.");
        }));

        routes.put("21", new MenuOption("Articles - Modifier un article par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article : ");
            consumeLine();
            String name = ScannerUtils.getString("Nouveau nom : ");
            String brand = ScannerUtils.getString("Nouvelle marque : ");
            String description = ScannerUtils.getString("Nouvelle description : ");
            double price = ScannerUtils.getDouble("Nouveau prix : ");
            consumeLine();
            articleRepo.updateArticle(description, brand, name, price, id);
            System.out.println("Article mis à jour.");
        }));

        routes.put("22", new MenuOption("Articles - Supprimer un article par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article à supprimer : ");
            consumeLine();
            articleRepo.deleteById(id);
            System.out.println("Article supprimé (si existant).");
        }));

        // --- CATÉGORIES ---
        routes.put("23", new MenuOption("Catégories - Lister triées par nom (A-Z)",
                () -> DisplayHelper.printList(categoryRepo.readAllByOrderByNameAsc())));

        routes.put("24", new MenuOption("Catégories - Lister triées par nom (Z-A)",
                () -> DisplayHelper.printList(categoryRepo.readAllByOrderByNameDesc())));

        routes.put("25", new MenuOption("Catégories - Rechercher par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie : ");
            consumeLine();
            DisplayHelper.printItems(categoryRepo.findById(id));
        }));

        routes.put("26", new MenuOption("Catégories - Rechercher par nom", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            DisplayHelper.printItems(categoryRepo.findCategoryByName(name));
        }));

        routes.put("27", new MenuOption("Catégories - Trouver ID par nom", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            DisplayHelper.printItems(categoryRepo.findCategoryIdByName(name));
        }));

        routes.put("28", new MenuOption("Catégories - Insérer une catégorie", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            categoryRepo.insertCategory(name);
            System.out.println("Catégorie insérée.");
        }));

        routes.put("29", new MenuOption("Catégories - Modifier le nom par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie : ");
            consumeLine();
            String name = ScannerUtils.getString("Nouveau nom : ");
            categoryRepo.UpdateCategoryById(id, name);
            System.out.println("Catégorie mise à jour.");
        }));

        routes.put("30", new MenuOption("Catégories - Supprimer une catégorie par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie à supprimer : ");
            consumeLine();
            categoryRepo.deleteById(id);
            System.out.println("Catégorie supprimée (si existante).");
        }));

        routes.put("q", new MenuOption("Quitter", () -> running.set(false)));

        ScannerUtils.getInstance();
        while (running.get()) {
            printMenu();
            String choice = ScannerUtils.getString("Votre choix : ").trim().toLowerCase();
            MenuOption option = routes.get(choice);
            if (option != null) {
                option.action().run();
            } else {
                System.out.println("Option invalide.");
            }
        }
    }

    private Category promptCategoryById(CategoryRepository categoryRepo) {
        long id = ScannerUtils.getLong("ID de la catégorie : ");
        consumeLine();
        Category category = categoryRepo.findById(id);
        if (category == null) {
            System.out.println("Catégorie introuvable.");
        }
        return category;
    }

    private void consumeLine() {
        var scanner = ScannerUtils.getInstance();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    private void printMenu() {
        System.out.println("\n=== MENU ===");
        routes.forEach((key, opt) -> System.out.println("[" + key + "] " + opt.label()));
    }
}