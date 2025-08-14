public class Main {
    public static void main(String[] args) {
// Задача 1: Проверка високосного года
        checkLeapYear(2023);
        checkLeapYear(2024);

        // Задача 2: Рекомендация версии приложения
        suggestAppVersion(0, 2014); // iOS, старый девайс
        suggestAppVersion(1, 2023); // Android, новый девайс

        // Задача 3: Расчёт дней доставки
        printDeliveryDays(95);
        printDeliveryDays(25);
        printDeliveryDays(150);
    }

    // ===== Решение задачи 1 =====
    public static void checkLeapYear(int year) {
        if (isLeapYear(year)) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 100 != 0 && year % 4 == 0);
    }

    // ===== Решение задачи 2 =====
    public static void suggestAppVersion(int osType, int deviceYear) {
        final int CURRENT_YEAR = 2023; // Можно заменить на LocalDate.now().getYear()
        boolean isLightVersion = deviceYear < CURRENT_YEAR;

        String osName = getOsName(osType);
        String version = isLightVersion ? "облегченную" : "обычную";

        System.out.println("Установите " + version + " версию приложения для " + osName + " по ссылке");
    }

    private static String getOsName(int osType) {
        return osType == 0 ? "iOS" : "Android";
    }

    // ===== Решение задачи 3 =====
    public static void printDeliveryDays(int deliveryDistance) {
        int days = calculateDeliveryDays(deliveryDistance);
        if (days == -1) {
            System.out.println("Доставка на расстояние " + deliveryDistance + " км невозможна");
        } else {
            System.out.println("Потребуется дней: " + days);
        }
    }

    public static int calculateDeliveryDays(int distance) {
        if (distance > 100) {
            return -1;
        }

        int days = 1;
        if (distance > 20) days++;
        if (distance > 60) days++;

        return days;
    }
}
