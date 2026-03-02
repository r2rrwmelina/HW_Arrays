package ru.netology.stats.hw_arrays.services;

public class StatsService {

    public long getAllSales(long[] sales) {
        long allSales = 0;
        for (long sale : sales) {
            allSales = allSales + sale;
        }
        return allSales;
    }

    public long getAverageSalesAmount(long[] sales) {
        long averageSalesAmount = 0;
        averageSalesAmount = getAllSales(sales) / sales.length;
        return averageSalesAmount;
    }

    public int getMonthWithMaxSales(long[] sales) {
        int maxSaleMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxSaleMonth]) {
                maxSaleMonth = i;
            }
        }
        return maxSaleMonth + 1;
    }

    public int getMonthWithMinSales(long[] sales) {
        int minSaleMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minSaleMonth]) {
                minSaleMonth = i;
            }
        }
        return minSaleMonth + 1;
    }

    public int getMonthsBelowAverage(long[] sales) {
        int monthsBelowAverage = 0;
        long averageSale = getAverageSalesAmount(sales);
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < averageSale) {
                monthsBelowAverage++;
            }
        }
        return monthsBelowAverage;
    }

    public int getMonthsAboveAverage(long[] sales) {
        int monthsAboveAverage = 0;
        long averageSale = getAverageSalesAmount(sales);
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > averageSale) {
                monthsAboveAverage++;
            }
        }
        return monthsAboveAverage;
    }
}