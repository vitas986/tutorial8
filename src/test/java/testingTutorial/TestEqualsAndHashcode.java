package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

public class TestEqualsAndHashcode {

    @Test
    @DisplayName("Lecturer equals implies matching hashCode (expected to fail)")
    void lecturerEqualsHashCodeContractFails() {
        Lecturer lecturerOne = new Lecturer(1, "Ada", "Lovelace");
        Lecturer lecturerTwo = new Lecturer(1, "Ada", "DifferentName");

        assumeTrue(lecturerOne.equals(lecturerTwo), "Precondition: lecturers should be equal");
        assertEquals(lecturerOne.hashCode(), lecturerTwo.hashCode(),
                "Equal lecturers should have identical hash codes");
    }

    @Test
    @DisplayName("Student equals implies matching hashCode (should pass)")
    void studentEqualsHashCodeContractHolds() {
        Student studentOne = new Student(7, "Alan", "Turing");
        Student studentTwo = new Student(7, "Alan", "Turing");

        assumeTrue(studentOne.equals(studentTwo), "Precondition: students should be equal");
        assertEquals(studentOne.hashCode(), studentTwo.hashCode(),
                "Equal students must have identical hash codes");
    }
}
