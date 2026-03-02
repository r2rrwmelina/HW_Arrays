package ru.netology.stats.hw_arrays.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldCountAllSales() {
        StatsService service = new StatsService();
        long expected = 180;
        long actual = service.getAllSales(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCountAverageSalesAmount() {
        StatsService service = new StatsService();
        long expected = 15;
        long actual = service.getAverageSalesAmount(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMonthWithMaxSales() {
        StatsService service = new StatsService();
        int expected = 8;
        int actual = service.getMonthWithMaxSales(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMonthWithMinSales() {
        StatsService service = new StatsService();
        int expected = 9;
        int actual = service.getMonthWithMinSales(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalcMonthsBelowAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.getMonthsBelowAverage(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalcMonthsAboveAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.getMonthsAboveAverage(sales);
        Assertions.assertEquals(expected, actual);
    }
}