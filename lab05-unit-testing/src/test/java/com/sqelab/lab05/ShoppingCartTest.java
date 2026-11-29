
package com.sqelab.lab05;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    @DisplayName("TC-01: Add single item")
    void testAddItem() {
        cart.addItem("Apple", 100, 2);

        assertAll("Item details",
                () -> assertEquals(200.0, cart.getTotal(), 0.001),
                () -> assertEquals(2, cart.getItemCount())
        );
    }

    @Test
    @DisplayName("TC-02: Add same item again")
    void testDuplicateItem() {
        cart.addItem("Apple", 100, 2);
        cart.addItem("Apple", 100, 3);
        assertEquals(5, cart.getItemCount());
    }

    @Test
    @DisplayName("TC-03: Invalid price")
    void testInvalidPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Apple", 0, 2));
    }

    @Test
    @DisplayName("TC-04: Invalid quantity")
    void testInvalidQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Apple", 100, 0));
    }

    @Test
    @DisplayName("TC-05: Empty item name")
    void testEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("", 100, 2));
    }

    @Test
    @DisplayName("TC-06: Calculate total")
    void testTotal() {
        cart.addItem("Apple", 100, 2);
        cart.addItem("Mango", 150, 2);
        assertEquals(500.0, cart.getTotal(), 0.001);
    }

    @ParameterizedTest(name = "{0}: Discount {1}%")
    @CsvSource({
            "TC-07, 0, 200",
            "TC-08, 50, 100"
    })
    void testValidDiscount(String testId, double discount,
                           double expectedTotal) {
        cart.addItem("Apple", 100, 2);
        cart.applyDiscount(discount);
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @ParameterizedTest(name = "{0}: Invalid discount {1}%")
    @CsvSource({
            "TC-09, -1",
            "TC-10, 51"
    })
    void testInvalidDiscount(String testId, double discount) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.applyDiscount(discount));
    }

    @Test
    @DisplayName("TC-11: Remove existing item")
    void testRemoveItem() {
        cart.addItem("Apple", 100, 2);
        assertTrue(cart.removeItem("Apple"));
    }

    @Test
    @DisplayName("TC-12: Remove missing item")
    void testRemoveMissingItem() {
        assertFalse(cart.removeItem("Mango"));
    }

    @Test
    @DisplayName("TC-13: Calculate item count")
    void testItemCount() {
        cart.addItem("Apple", 100, 2);
        cart.addItem("Mango", 150, 3);
        assertEquals(5, cart.getItemCount());
    }
}
