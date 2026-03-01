package ru.netology.stats.hw_arrays.services;

public class StatsService {

    public int getAllSales (int[] sales) {
        int allSales = 0;
        for (int sale : sales) {
            allSales = allSales + sale;
        }
        return allSales;
    }

    public int getAverageSalesAmount (int[] sales) {
        int averageSalesAmount = 0;
        averageSalesAmount = getAllSales(sales) / sales.length;
        return averageSalesAmount;
    }

    public int getMonthWithMaxSales (int[] sales) {
        int maxSaleMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxSaleMonth]) {
                maxSaleMonth = i;
            }
        }
        return maxSaleMonth + 1;
    }

    public int getMonthWithMinSales (int[] sales) {
        int minSaleMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minSaleMonth]) {
                minSaleMonth = i;
            }
        }
        return minSaleMonth + 1;
    }

    public int getMonthsBelowAverage (int[] sales) {
        int monthsBelowAverage = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < getAverageSalesAmount(sales)) {
                monthsBelowAverage++;
            }
        }
        return monthsBelowAverage;
    }

    public int getMonthsAboveAverage (int[] sales) {
        int monthsAboveAverage = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > getAverageSalesAmount(sales)) {
                monthsAboveAverage++;
            }
        }
        return monthsAboveAverage;
    }
}
