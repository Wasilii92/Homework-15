package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product>productStorage;
    private final Map<UUID, Article>articleStorage;


    public StorageService(Map<UUID, Product> productStorage, Map<UUID, Article> articleStorage) {
        this.productStorage = new HashMap<>();
        this.articleStorage = new HashMap<>();
        initializeTestData();
    }
    private void initializeTestData() {
        // Создаем и добавляем тестовые продукты
        Product laptop = new SimpleProduct("Ноутбук", 75000,  UUID.fromString("11111111-1111-1111-1111-111111111111"));
        Product phone = new DiscountedProduct("Смартфон", 35000, 15,  UUID.fromString("22222222-2222-2222-2222-222222222222"));
        Product headphones = new FixPriceProduct("Наушники", UUID.fromString("33333333-3333-3333-3333-333333333333"));
        Product tablet = new SimpleProduct("Планшет", 25000, UUID.fromString("44444444-4444-4444-4444-444444444444"));
        Product charger = new SimpleProduct("Зарядное устройство", 1500,  UUID.fromString("55555555-5555-5555-5555-555555555555"));
        Product mouse = new SimpleProduct("Мышь", 1200,  UUID.fromString("66666666-6666-6666-6666-666666666666"));

        productStorage.put(laptop.getId(), laptop);
        productStorage.put(phone.getId(), phone);
        productStorage.put(headphones.getId(), headphones);
        productStorage.put(tablet.getId(), tablet);
        productStorage.put(charger.getId(), charger);
        productStorage.put(mouse.getId(), mouse);

    // Создаем и добавляем тестовые статьи
    Article article1 = new Article(
            "Обзор ноутбуков 2024 года",
            "Новые ноутбуки 2024 года стали мощнее и энергоэффективнее.",
            UUID.randomUUID()
    );

    Article article2 = new Article(
            "Как выбрать смартфон",
            "При выборе смартфона обратите внимание на процессор, камеру и время работы от аккумумулятора.",
            UUID.randomUUID()
    );

    Article article3 = new Article(
            "Лучшие наушники 2024",
            "Топ-5 наушников по версии экспертов. Sony, Bose, Apple и другие.",
            UUID.randomUUID()
    );

        articleStorage.put(article1.getId(), article1);
        articleStorage.put(article2.getId(), article2);
        articleStorage.put(article3.getId(), article3);
}
    // Метод для получения коллекции всех продуктов
    public Collection<Product> getAllProducts() {
        return Collections.unmodifiableCollection(productStorage.values());
    }

    // Метод для получения коллекции всех статей
    public Collection<Article> getAllArticles() {
        return Collections.unmodifiableCollection(articleStorage.values());
    }

    // Дополнительные методы для получения конкретных объектов по ID

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productStorage.get(id));
    }

    public Optional<Article> getArticleById(UUID id) {
        return Optional.ofNullable(articleStorage.get(id));
    }

    // Дополнительные методы для добавления новых объектов

    public Product addProduct(Product product) {
        productStorage.put(product.getId(), product);
        return product;
    }

    public Article addArticle(Article article) {
        articleStorage.put(article.getId(), article);
        return article;
    }

    // Дополнительные методы для удаления объектов

    public boolean removeProduct(UUID id) {
        return productStorage.remove(id) != null;
    }

    public boolean removeArticle(UUID id) {
        return articleStorage.remove(id) != null;
    }

    // Метод для получения количества продуктов
    public int getProductCount() {
        return productStorage.size();
    }

    // Метод для получения количества статей
    public int getArticleCount() {
        return articleStorage.size();
    }

    public Collection<Searchable> getAllSearchable() {
        List<Searchable> result = new ArrayList<>();
        result.addAll(productStorage.values());
        result.addAll(articleStorage.values());
        return result;
    }

}

