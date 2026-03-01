package org.skypro.skyshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    // Вспомогательный метод для создания тестового продукта
    private Product createTestProduct(String name) {
        return new SimpleProduct(name, 100, UUID.randomUUID());
    }

    @Test
    void search_shouldReturnEmptyList_whenStorageIsEmpty() {

        when(storageService.getAllSearchable()).thenReturn(Collections.emptyList());

        Collection<SearchResult> results = searchService.search("anything");

        assertThat(results).isEmpty();
    }

    @Test
    void search_shouldReturnEmptyList_whenNoMatches() {

        Product product1 = createTestProduct("Телефон");
        Product product2 = createTestProduct("Планшет");
        when(storageService.getAllSearchable()).thenReturn(List.of(product1, product2));


        Collection<SearchResult> results = searchService.search("Ноутбук");


        assertThat(results).isEmpty();
    }

    @Test
    void search_shouldReturnSingleResult_whenMatchFound() {

        Product matchingProduct = createTestProduct("Тестовый продукт");
        Product otherProduct = createTestProduct("Другой продукт");
        when(storageService.getAllSearchable()).thenReturn(List.of(matchingProduct, otherProduct));


        Collection<SearchResult> results = searchService.search("Тестовый");


        assertThat(results).hasSize(1);
        SearchResult result = results.iterator().next();
        assertThat(result.getName()).contains("Тестовый");
    }
}