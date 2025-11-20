package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestUnmodfiableLists {

    @Test
    @DisplayName("Unmodifiable list add should throw UnsupportedOperationException")
    void unmodifiableListPreventsAdd() {
        List<String> original = Arrays.asList("a", "b", "c");
        List<String> unmodifiable = Collections.unmodifiableList(original);

        assertThrows(UnsupportedOperationException.class, () -> unmodifiable.add("d"));
    }

    @Test
    @DisplayName("Unmodifiable list can still be iterated")
    void unmodifiableListCanBeIterated() {
        List<String> original = Arrays.asList("a", "b", "c");
        List<String> unmodifiable = Collections.unmodifiableList(original);

        int count = 0;
        for (String ignored : unmodifiable) {
            count++;
        }

        assertEquals(original.size(), count);
    }
}
