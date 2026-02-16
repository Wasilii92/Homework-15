package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private String name;
    private final UUID id;


    public Product(String name, UUID id1) {
        this.id = id1;
        if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Название продукта не может быть пустым");
    }
        this.name = name;

    }

    @Override
    @JsonIgnore
    public String getSearchTerm() {

        return name;
    }

    @Override
    @JsonIgnore
    public String getContentType() {
        return "PRODUCT";
    }
@Override
    public String getName(){
        return name;
    }

    public abstract int getPrice();
    public abstract boolean isSpecial();
    public abstract String toString();
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public UUID getId() {            // реализация метода
        return id;
    }
}
