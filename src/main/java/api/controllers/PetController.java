package api.controllers;

import api.models.Pet;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;

public class PetController {

    @Step("Создать питомца")
    public void createPet(Pet pet) {
        given()
                .contentType("application/json")
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .statusCode(200);
    }

    @Step("Получить питомца с ID {id}")
    public Pet getPet(long id) {
        return given()
                .when()
                .get("/pet/" + id)
                .then()
                .statusCode(200)
                .extract()
                .as(Pet.class);
    }

    @Step("Получить HTTP-статус питомца с ID {id}")
    public int getPetStatusCode(long id) {
        return given()
                .when()
                .get("/pet/" + id)
                .then()
                .extract()
                .statusCode();
    }

    @Step("Обновить данные питомца")
    public void updatePet(Pet pet) {
        given()
                .contentType("application/json")
                .body(pet)
                .when()
                .put("/pet")
                .then()
                .statusCode(200);
    }

    @Step("Удалить питомца с ID {id}")
    public void deletePet(long id) {
        given()
                .when()
                .delete("/pet/" + id)
                .then()
                .statusCode(200);
    }
}
