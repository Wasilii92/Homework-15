package org.skypro.skyshop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.exception.NoSuchProductException; // ваше новое исключение
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    private final UUID validProductId = UUID.randomUUID();
    private final UUID invalidProductId = UUID.randomUUID();

    @Test
    void addProduct_shouldThrowNoSuchProductException_whenProductNotFound() {

        when(storageService.getProductById(invalidProductId)).thenReturn(Optional.empty());


        assertThatThrownBy(() -> basketService.addProduct(invalidProductId))
                .isInstanceOf(NoSuchProductException.class)
                .hasMessageContaining("Продукт с id " + invalidProductId);
    }

    @Test
    void addProduct_shouldInvokeBasketAdd_whenProductExists() {
        Product product = new SimpleProduct("Тест", 100, validProductId);
        when(storageService.getProductById(validProductId)).thenReturn(Optional.of(product));

        basketService.addProduct(validProductId);

        verify(productBasket, times(1)).addProduct(validProductId);
    }

    @Test
    void getUserBasket_shouldReturnEmptyBasket_whenBasketIsEmpty() {
        // given
        when(productBasket.getBasket()).thenReturn(Map.of());

        // when
        UserBasket userBasket = basketService.getUserBasket();

        // then
        assertThat(userBasket.getItems()).isEmpty();
        assertThat(userBasket.getTotal()).isZero();
    }

    @Test
    void getUserBasket_shouldReturnCorrectBasket_whenBasketHasItems() {
        // given
        UUID productId1 = UUID.randomUUID();
        UUID productId2 = UUID.randomUUID();
        Product product1 = new SimpleProduct("Товар1", 500, productId1);
        Product product2 = new SimpleProduct("Товар2", 300, productId2);

        when(productBasket.getBasket()).thenReturn(Map.of(
                productId1, 2,
                productId2, 1
        ));
        when(storageService.getProductById(productId1)).thenReturn(Optional.of(product1));
        when(storageService.getProductById(productId2)).thenReturn(Optional.of(product2));

        // when
        UserBasket userBasket = basketService.getUserBasket();

        // then
        assertThat(userBasket.getItems()).hasSize(2);
        // Проверяем общую стоимость: 2*500 + 1*300 = 1300
        assertThat(userBasket.getTotal()).isEqualTo(1300);

        // Дополнительно можно проверить содержимое элементов
        BasketItem item1 = userBasket.getItems().get(0);
        BasketItem item2 = userBasket.getItems().get(1);
        // Порядок может быть любым, поэтому лучше сравнивать по id
        assertThat(userBasket.getItems())
                .anyMatch(item -> item.getProduct().getId().equals(productId1) && item.getCount() == 2)
                .anyMatch(item -> item.getProduct().getId().equals(productId2) && item.getCount() == 1);
    }
}