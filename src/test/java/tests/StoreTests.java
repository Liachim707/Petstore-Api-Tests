package tests;

import api.controllers.StoreController;
import api.models.Store;
import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Store — управление заказами")
public class StoreTests extends BaseTest {

    private final StoreController storeController = new StoreController();

    @Test
    @Story("Создание заказа")
    @DisplayName("Создание заказа")
    @Description("Проверяет создание заказа и значения полей в ответе API.")
    void createOrderTest() {
        Store order = new Store(987654321L, 123456789L, 2, "placed");

        Store response = storeController.createOrder(order);

        assertThat(response.getId()).isEqualTo(order.getId());
        assertThat(response.getPetId()).isEqualTo(order.getPetId());
        assertThat(response.getQuantity()).isEqualTo(2);
        assertThat(response.getStatus()).isEqualTo("placed");
    }

    @Test
    @Story("Получение заказа")
    @DisplayName("Получение созданного заказа")
    @Description("Проверяет, что заказ доступен по идентификатору после создания.")
    void getOrderTest() {
        Store order = new Store(987654322L, 123456789L, 3, "placed");
        storeController.createOrder(order);

        Store response = storeController.getOrder(order.getId());

        assertThat(response.getId()).isEqualTo(order.getId());
        assertThat(response.getPetId()).isEqualTo(order.getPetId());
        assertThat(response.getQuantity()).isEqualTo(3);
        assertThat(response.getStatus()).isEqualTo("placed");
    }

    @Test
    @Story("Удаление заказа")
    @DisplayName("Удаление заказа")
    @Description("Проверяет успешное удаление и отсутствие заказа после операции.")
    void deleteOrderTest() {
        Store order = new Store(987654320L, 123456789L, 1, "placed");
        storeController.createOrder(order);

        storeController.deleteOrder(order.getId());

        assertThat(storeController.getOrderStatusCode(order.getId()))
                .as("После удаления API должен вернуть 404")
                .isEqualTo(404);
    }
}
