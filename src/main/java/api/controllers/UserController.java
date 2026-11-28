package api.controllers;

import api.models.User;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;

public class UserController {

    @Step("Создать пользователя")
    public void createUser(User user) {
        given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/user")
                .then()
                .statusCode(200);
    }

    @Step("Получить пользователя {username}")
    public User getUser(String username) {
        return given()
                .when()
                .get("/user/" + username)
                .then()
                .statusCode(200)
                .extract()
                .as(User.class);
    }

    @Step("Получить HTTP-статус пользователя {username}")
    public int getUserStatusCode(String username) {
        return given()
                .when()
                .get("/user/" + username)
                .then()
                .extract()
                .statusCode();
    }

    @Step("Обновить пользователя {username}")
    public void updateUser(String username, User user) {
        given()
                .contentType("application/json")
                .body(user)
                .when()
                .put("/user/" + username)
                .then()
                .statusCode(200);
    }

    @Step("Удалить пользователя {username}")
    public void deleteUser(String username) {
        given()
                .when()
                .delete("/user/" + username)
                .then()
                .statusCode(200);
    }
}
