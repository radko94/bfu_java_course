package edu.bfu.javacourse.hw07multilevelinheritance.animal;

import edu.bfu.javacourse.hw07multilevelinheritance.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AnimalSamplesTest {
    @Test
    void returnsThreeBreedObjects() {
        assertEquals(3, AnimalSamples.defaults().size());
        assertEquals(
                "Siamese{species='dog', animalClass='mammal', breed='Siamese', name='Luna', age=3}",
                AnimalSamples.defaults().getFirst().show()
        );
        assertEquals("Animal{species='cat', animalClass='mammal'}", new Animal("cat", "mammal").show());
        assertEquals("Cat{species='dog', animalClass='mammal', breed='British Shorthair'}", new Cat("British Shorthair").show());
    }

    @Test
    void validatesAnimalFields() {
        assertEquals(
                "Invalid species. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Animal(" ", "mammal")).getMessage()
        );
        assertEquals(
                "Invalid animal class. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Animal("cat", " ")).getMessage()
        );
        assertEquals(
                "Invalid breed. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Cat(" ")).getMessage()
        );
        assertEquals(
                "Invalid cat age value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> new Persian("Milo", 0)).getMessage()
        );
    }
}
