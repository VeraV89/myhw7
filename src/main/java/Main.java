import ru.netology.stats.myhw7.stats.StatsService;

public class Main {

    public static void main(String[] args) {
        StatsService service = new StatsService();

        int[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        System.out.println("Сумма: " + service.sum(sales));
        System.out.println("Среднее: " + service.getAboveAverageSales(sales));
        System.out.println("Месяц max: " + service.getMaxMonth(sales));
        System.out.println("Месяц min: " + service.getMinMonth(sales));
        System.out.println("Ниже среднего: " + service.getABelowSales(sales));
        System.out.println("Выше среднего: " + service.getAboveAverageSales(sales));
    }
}
