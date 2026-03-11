package com.infections.simulation.vectors2D;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class Vector2DTest {

    @Test
    void testAbs() {
        
        // given
        Vector2D vector = new Vector2D(3.0, 4.0);

        // when
        double length = vector.abs();

        // then
        assertEquals(5.0, length, 0.001, "The magnitude of the vector should be 5.0");
    }


    @Test
    void testCdot() {

        // given
        Vector2D vector1 = new Vector2D(1.0, 2.0);
        Vector2D vector2 = new Vector2D(3.0, 4.0);

        // when
        double dotProduct = vector1.cdot(vector2);

        // then
        assertEquals(11.0, dotProduct, 0.001, "The dot product should be 11.0");
    }
    

    @Test
    void testSetComponents() {
        // given
        Vector2D vector = new Vector2D(0.0, 0.0);

        // when
        vector.setComponents(5.5, 10.2);

        // then
        assertEquals(5.5, vector.getX());
        assertEquals(10.2, vector.getY());
    }
}
