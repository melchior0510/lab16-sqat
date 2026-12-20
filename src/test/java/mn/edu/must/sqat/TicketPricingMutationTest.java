package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Лаб 16 — PR #2: PIT-ийн амьд мутантуудыг алах нэмэлт тестүүд.
 * Анги бүрийн ирмэг × weekend × groupSize-ийн хослолыг СПЕЦИФИКАЦИАС гаргасан.
 */
class TicketPricingMutationTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "finalPrice({0}, weekend={1}, group={2}) = {3}")
    @DisplayName("finalPrice: ангийн ирмэг × weekend × групп хослолууд")
    @CsvSource({
        "0, true, 10, 0",
        "5, false, 9, 0",
        "6, true, 10, 5100",
        "17, true, 9, 6000",
        "17, false, 10, 4250",
        "18, false, 10, 8500",
        "64, true, 10, 10200",
        "65, false, 9, 4000",
        "65, true, 10, 4080",
        "120, true, 1, 4800",
        "120, false, 10, 3400"
    })
    void finalPriceBoundaryMatrix(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }
}
