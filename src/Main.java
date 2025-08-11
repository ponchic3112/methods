import java.time.LocalDate;

public class Main {
    public static String proverkaYear(int year) {
        if (year >= 1584 && year % 4 == 0) {
            switch (year) {
                case 1700:
                case 1800:
                case 1900:
                    return year + " год не является високосным";
                default:
                    return year + " год является високосным";
            }
        } else {
            return year + " год не является високосным";
        }
    }

    public static String client (int currentYear, char clientOS) {
        if (clientOS == 0 && currentYear < 2015) {
            return "Установите облегченную версию приложения для iOS по ссылке";
        } else  if (clientOS == 0 && currentYear >= 2015) {
            return "Установите версию приложения для iOS по ссылке";
        } else if (clientOS == 1 && currentYear < 2015) {
            return "Установите облегченную версию приложения для Android по ссылке";
        } else {
            return "Установите версию приложения для Android по ссылке";
        }
    }

    public static String delivery(int deliveryDistance) {
        int deliveryDay = 1;
        if (deliveryDistance <= 20) {
            return "Потребуется дней: "+deliveryDay;
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            deliveryDay = deliveryDay + 1;
            return "Потребуется дней: "+deliveryDay;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            deliveryDay = deliveryDay + 2;
            return "Потребуется дней: " + deliveryDay;
        } else {
            return "Свыше 100 км доставки нет";
        }
    }

    public static void main(String[] args) {
        System.out.println("Задача 1");
        int year = 2000;
        String result = proverkaYear(year);
        System.out.println(result);

        System.out.println("Задача 2");
        int currentYear = LocalDate.now().getYear();
        char clientOS = 0;
        String device = client(currentYear, clientOS);
        System.out.println(device);

        System.out.println("Задача 3");
        int deliveryDistance = 95;
        String data = delivery(deliveryDistance);
        System.out.println(data);
    }
}