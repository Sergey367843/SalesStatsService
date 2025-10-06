package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatsServiceTest {

    // Тестовые данные
    private final long[] testSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldCalculateSum() {
        StatsService service = new StatsService();
        long expected = 8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18;
        long actual = service.sumSales(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverage() {
        StatsService service = new StatsService();
        long expected = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12;
        long actual = service.averageSale(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMonthWithMaxSale() {
        StatsService service = new StatsService();
        // Максимальные продажи 20 в месяцах 6 и 8 (индексы 5 и 7), должен вернуть последний - 8
        int expected = 8;
        int actual = service.monthMaxSale(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMonthWithMinSale() {
        StatsService service = new StatsService();
        // Минимальные продажи 7 в месяце 9 (индекс 8)
        int expected = 9;
        int actual = service.monthMinSale(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsBelowAverage() {
        StatsService service = new StatsService();
        // Среднее значение = 180 / 12 = 15
        // Месяцы с продажами ниже 15: 1(8), 3(13), 9(7), 10(14), 11(14) = 5 месяцев
        int expected = 5;
        int actual = service.countMonthsBelowAverage(testSales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsAboveAverage() {
        StatsService service = new StatsService();
        // Среднее значение = 180 / 12 = 15
        // Месяцы с продажами выше 15: 5(17), 6(20), 7(19), 8(20), 12(18) = 5 месяцев
        int expected = 5;
        int actual = service.countMonthsAboveAverage(testSales);
        assertEquals(expected, actual);
    }

    // Дополнительные тесты для проверки граничных случаев
    @Test
    void shouldHandleEmptyArray() {
        StatsService service = new StatsService();
        long[] emptySales = {};

        assertEquals(0, service.sumSales(emptySales));
        assertEquals(0, service.averageSale(emptySales));
        assertEquals(0, service.countMonthsBelowAverage(emptySales));
        assertEquals(0, service.countMonthsAboveAverage(emptySales));
    }

    @Test
    void shouldHandleSingleElement() {
        StatsService service = new StatsService();
        long[] singleSale = {100};

        assertEquals(100, service.sumSales(singleSale));
        assertEquals(100, service.averageSale(singleSale));
        assertEquals(1, service.monthMaxSale(singleSale));
        assertEquals(1, service.monthMinSale(singleSale));
        assertEquals(0, service.countMonthsBelowAverage(singleSale));
        assertEquals(0, service.countMonthsAboveAverage(singleSale));
    }
}