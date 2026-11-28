package tests;

import api.controllers.PetController;
import api.models.Pet;
import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Pet — управление питомцами")
public class PetTests extends BaseTest {

    private final PetController petController = new PetController();

    @Test
    @Story("Создание питомца")
    @DisplayName("Создание питомца")
    @Description("Проверяет создание питомца и получение сохранённых данных через API.")
    void createPetTest() {
        Pet pet = new Pet(123456789L, "Barsik", "available");

        petController.createPet(pet);
        Pet createdPet = petController.getPet(pet.getId());

        assertThat(createdPet.getId()).isEqualTo(pet.getId());
        assertThat(createdPet.getName()).isEqualTo("Barsik");
        assertThat(createdPet.getStatus()).isEqualTo("available");
    }

    @Test
    @Story("Обновление питомца")
    @DisplayName("Обновление данных питомца")
    @Description("Проверяет изменение имени и статуса существующего питомца.")
    void updatePetTest() {
        Pet pet = new Pet(123456788L, "Murzik", "available");
        petController.createPet(pet);

        pet.setName("MurzikUpdated");
        pet.setStatus("sold");
        petController.updatePet(pet);

        Pet updatedPet = petController.getPet(pet.getId());

        assertThat(updatedPet.getId()).isEqualTo(pet.getId());
        assertThat(updatedPet.getName()).isEqualTo("MurzikUpdated");
        assertThat(updatedPet.getStatus()).isEqualTo("sold");
    }

    @Test
    @Story("Удаление питомца")
    @DisplayName("Удаление питомца")
    @Description("Проверяет успешный ответ удаления и отсутствие питомца после удаления.")
    void deletePetTest() {
        Pet pet = new Pet(123456787L, "DeleteMe", "available");
        petController.createPet(pet);

        petController.deletePet(pet.getId());

        assertThat(petController.getPetStatusCode(pet.getId()))
                .as("После удаления API должен вернуть 404")
                .isEqualTo(404);
    }
}
