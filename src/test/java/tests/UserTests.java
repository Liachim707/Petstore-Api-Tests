package tests;

import api.controllers.UserController;
import api.models.User;
import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("User — управление пользователями")
public class UserTests extends BaseTest {

    private final UserController userController = new UserController();

    @Test
    @Story("Создание пользователя")
    @DisplayName("Создание пользователя")
    @Description("Проверяет создание пользователя и получение его данных.")
    void createUserTest() {
        String username = "test_user_123";
        User user = new User(555555L, username, "Ivan", "Ivanov",
                "ivan@test.com", "password123", "+79999999999");

        userController.createUser(user);
        User response = userController.getUser(username);

        assertThat(response.getId()).isEqualTo(user.getId());
        assertThat(response.getUsername()).isEqualTo(username);
        assertThat(response.getFirstName()).isEqualTo("Ivan");
        assertThat(response.getLastName()).isEqualTo("Ivanov");
        assertThat(response.getEmail()).isEqualTo("ivan@test.com");
    }

    @Test
    @Story("Обновление пользователя")
    @DisplayName("Обновление данных пользователя")
    @Description("Проверяет изменение имени, фамилии, электронной почты и телефона.")
    void updateUserTest() {
        String username = "test_user_124";
        User user = new User(555556L, username, "Ivan", "Ivanov",
                "ivan@test.com", "password123", "+79999999999");
        userController.createUser(user);

        User updatedUser = new User(555556L, username, "Petr", "Petrov",
                "petr@test.com", "newpassword", "+78888888888");
        userController.updateUser(username, updatedUser);

        User response = userController.getUser(username);

        assertThat(response.getUsername()).isEqualTo(username);
        assertThat(response.getFirstName()).isEqualTo("Petr");
        assertThat(response.getLastName()).isEqualTo("Petrov");
        assertThat(response.getEmail()).isEqualTo("petr@test.com");
        assertThat(response.getPhone()).isEqualTo("+78888888888");
    }

    @Test
    @Story("Удаление пользователя")
    @DisplayName("Удаление пользователя")
    @Description("Проверяет успешное удаление и отсутствие пользователя после операции.")
    void deleteUserTest() {
        String username = "test_user_125";
        User user = new User(555557L, username, "Test", "User",
                "test@test.com", "password", "123456789");
        userController.createUser(user);
        userController.deleteUser(username);

        assertThat(userController.getUserStatusCode(username))
                .as("После удаления API должен вернуть 404")
                .isEqualTo(404);
    }
}
