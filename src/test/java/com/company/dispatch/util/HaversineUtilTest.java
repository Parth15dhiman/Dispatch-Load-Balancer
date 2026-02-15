package com.company.dispatch.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HaversineUtilTest {

    @Test
    void distanceBetweenSamePointsShouldBeZero() {
        double distance = HaversineUtil.distanceInKm(
                28.6139, 77.2090,
                28.6139, 77.2090
        );

        assertEquals(0.0, distance, 0.0001);
    }

    @Test
    void distanceBetweenDelhiAndNoidaShouldBePositive() {
        double distance = HaversineUtil.distanceInKm(
                28.6139, 77.2090, // Delhi
                28.5355, 77.3910  // Noida
        );

        // Expected roughly ~20 km
        assertEquals(true, distance > 15 && distance < 30);
    }
}
