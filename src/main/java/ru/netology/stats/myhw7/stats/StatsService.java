package ru.netology.stats.myhw7.stats;

public class StatsService {

    public int sum(int[] sales) {
        int sum = 0;
        for (int sale : sales) {
            sum += sale;
        }
        return sum;
    }

    public int getAverageSales(int[] sales) {
        return sum(sales) / sales.length;
    }

    public int getMaxMonth(int[] sales) {
        int maxMonth = 0;
        for (int month = 0; month < sales.length; month++) {
            if (sales[month] >= sales[maxMonth]) {
                maxMonth = month;
            }
        }
        return maxMonth + 1;
    }

    public int getMinMonth(int[] sales) {
        int minMonth = 0;
        for (int month = 0; month < sales.length; month++) {
            if (sales[month] <= sales[minMonth]) {
                minMonth = month;
            }
        }
        return minMonth + 1;
    }

    public int getAboveAverageSales(int[] sales) {
        int Average= getAverageSales(sales);
        int count = 0;
        for(long sale : sales) {
            if (sale < Average) {
                count++;
            }
        }
        return count;
    }

    public int getABelowSales(int[] sales) {
        int Average= getAverageSales(sales);
        int count = 0;
        for(long sale : sales) {
            if (sale > Average) {
                count++;
            }
        }
        return count;
    }
}
