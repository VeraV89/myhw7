package ru.netology.stats.myhw7.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    int[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldCalculateSum() {
        StatsService service = new StatsService();

        int expected = 180;
        int actual = service.sum(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAverageSales() {
        StatsService service = new StatsService();

        int expected = 15;
        int actual = service.getAverageSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMaxSalesMonth() {
        StatsService service = new StatsService();

        int expected = 8;
        int actual = service.getMaxMonth(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();

        int expected = 9;
        int actual = service.getMinMonth(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindBelowAverageSales() {
        StatsService service = new StatsService();

        int expected = 5;
        int actual = service.getABelowSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindAboveAverageSales() {
        StatsService service = new StatsService();

        int expected = 5;
        int actual = service.getAboveAverageSales(sales);

        Assertions.assertEquals(expected, actual);
    }
}

