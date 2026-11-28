package api.controllers;

import api.models.Store;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;

public class StoreController {

    @Step("Создать заказ")
    public Store createOrder(Store order) {
        return given()
                .contentType("application/json")
                .body(order)
                .when()
                .post("/store/order")
                .then()
                .statusCode(200)
                .extract()
                .as(Store.class);
    }

    @Step("Получить заказ с ID {id}")
    public Store getOrder(long id) {
        return given()
                .when()
                .get("/store/order/" + id)
                .then()
                .statusCode(200)
                .extract()
                .as(Store.class);
    }

    @Step("Получить HTTP-статус заказа с ID {id}")
    public int getOrderStatusCode(long id) {
        return given()
                .when()
                .get("/store/order/" + id)
                .then()
                .extract()
                .statusCode();
    }

    @Step("Удалить заказ с ID {id}")
    public void deleteOrder(long id) {
        given()
                .when()
                .delete("/store/order/" + id)
                .then()
                .statusCode(200);
    }
}
