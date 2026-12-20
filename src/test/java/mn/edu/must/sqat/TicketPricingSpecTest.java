package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Лаб 16 — PR #1: СПЕЦИФИКАЦИАС (Javadoc) гаргасан EP + BVA тестүүд.
 * Хүлээгдэх утга бүр test-design.md-ийн төлөвлөгөөнөөс (кодоос БИШ) ирсэн.
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "basePrice({0}) = {1}")
    @DisplayName("basePrice: ангиудын зааг утгууд (T2-T9)")
    @CsvSource({
        "0, 0",
        "5, 0",
        "6, 5000",
        "17, 5000",
        "18, 10000",
        "64, 10000",
        "65, 4000",
        "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest(name = "basePrice({0}) -> exception")
    @DisplayName("basePrice: хүчингүй нас exception (T1, T10, T11)")
    @ValueSource(ints = {-1, 121, -100, 1000})
    void basePriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));
    }

    @ParameterizedTest(name = "finalPrice({0}, weekend, 1) = {1}")
    @DisplayName("finalPrice: амралтын өдрийн 20% нэмэгдэл — ХЭМЖЭЭГ шалгана (T12-T18)")
    @CsvSource({
        "3, 0",
        "5, 0",
        "6, 6000",
        "12, 6000",
        "18, 12000",
        "30, 12000",
        "65, 4800",
        "70, 4800"
    })
    void finalPriceWeekendSurcharge(int age, int expected) {
        assertEquals(expected, tp.finalPrice(age, true, 1));
    }

    @ParameterizedTest(name = "finalPrice({0}, weekday, 1) = {1}")
    @DisplayName("finalPrice: энгийн өдөр нэмэгдэлгүй (T19-T22)")
    @CsvSource({
        "5, 0",
        "6, 5000",
        "30, 10000",
        "65, 4000"
    })
    void finalPriceWeekdayNoSurcharge(int age, int expected) {
        assertEquals(expected, tp.finalPrice(age, false, 1));
    }

    @ParameterizedTest(name = "finalPrice({0}, weekend={1}, group={2}) = {3}")
    @DisplayName("finalPrice: groupSize 9/10 заагийн 15% хөнгөлөлт (T23-T30)")
    @CsvSource({
        "30, false, 1, 10000",
        "30, false, 2, 10000",
        "30, false, 9, 10000",
        "30, false, 10, 8500",
        "30, false, 11, 8500",
        "30, false, 100, 8500",
        "30, true, 9, 12000",
        "30, true, 10, 10200"
    })
    void finalPriceGroupDiscountBoundary(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest(name = "finalPrice({0}, weekend, 10) = {1}")
    @DisplayName("finalPrice: нэмэгдэл + хөнгөлөлт хослол, нэмэгдлийн ДАРААХ үнээс (T31-T33)")
    @CsvSource({
        "12, 5100",
        "70, 4080",
        "3, 0"
    })
    void finalPriceSurchargeThenDiscount(int age, int expected) {
        assertEquals(expected, tp.finalPrice(age, true, 10));
    }

    @ParameterizedTest(name = "finalPrice(30, false, {0}) -> exception")
    @DisplayName("finalPrice: groupSize < 1 exception (T34-T36)")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void finalPriceInvalidGroupThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest(name = "finalPrice({0}, false, 1) -> exception")
    @DisplayName("finalPrice: хүчингүй нас basePrice-аас дамжина (T37-T38)")
    @ValueSource(ints = {-1, 121})
    void finalPriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, false, 1));
    }
}
