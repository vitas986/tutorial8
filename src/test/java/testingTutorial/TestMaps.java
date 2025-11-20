package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assumptions.*;

public class TestMaps {

    @Test
    @DisplayName("IdentityHashMap uses identity instead of equals (expected to fail)")
    void identityHashMapRequiresIdentity() {
        Map<String, Integer> identityMap = new IdentityHashMap<>();
        String keyOne = new String("key");
        String keyTwo = new String("key");
        identityMap.put(keyOne, 1);

        assumeTrue(keyOne.equals(keyTwo), "Precondition: keys should be equal");
        assertEquals(1, identityMap.get(keyTwo),
                "IdentityHashMap should allow lookup with an equal key");
    }

    @Test
    @DisplayName("HashMap relies on equals for key lookup (should pass)")
    void hashMapRespectsEquals() {
        Map<String, Integer> hashMap = new HashMap<>();
        String keyOne = new String("key");
        String keyTwo = new String("key");
        hashMap.put(keyOne, 1);

        assumeTrue(keyOne.equals(keyTwo), "Precondition: keys should be equal");
        assertEquals(1, hashMap.get(keyTwo),
                "HashMap should allow lookup with an equal key");
    }

}
