import java.util.concurrent.ThreadLocalRandom;
import java.time.LocalDate;
public class Main {
public static void yearCheck (int auditedYear) {
    if (auditedYear < 1583) {
        System.out.println(auditedYear + " год — невисокосный год");
    } else if ((auditedYear % 4 == 0 && auditedYear % 100 != 0) || auditedYear % 400 == 0) {
        System.out.println(auditedYear + " год — високосный год");
    } else {
        System.out.println(auditedYear + " год — невисокосный год");
    }
}
public static void weRecommendInstallingTheApplication (int operatingSystemYear,int operatingSystem ) {
    if (operatingSystem == 0 && operatingSystemYear > 2015) {
        System.out.println("Установите версию приложения для iOS по ссылке");
    }
    else if (operatingSystem == 0 && operatingSystemYear <= 2015) {
        System.out.println("Установите облегченную версию приложения для iOS по ссылке");
    }
    else if (operatingSystem == 1 && operatingSystemYear > 2015) {
        System.out.println("Установите версию приложения для Android по ссылке");
    }
    else if (operatingSystem == 1 && operatingSystemYear <= 2015) {
        System.out.println("Установите облегченную версию приложения для Android по ссылке");
    }
}
public static void calculateDeliveryDays (int deliveryDistance) {
    int deliveryDays = 1;
    if (deliveryDistance <= 20) {
        System.out.println("Доставка занимает " + deliveryDays + " день");
    } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
        deliveryDays++;
        System.out.println("Доставка занимает " + deliveryDays + " дня");
    } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
        deliveryDays += 2;
        System.out.println("Доставка занимает " + deliveryDays + " дня");
    } else if (deliveryDistance > 100) {
        System.out.println("Доставки нет");
    }
}
    public static void main(String[] args) {
        System.out.println("Задание N 1");
    int minYear = 1500;
    int maxYear = 2200;
       int randomYear = ThreadLocalRandom.current().nextInt(minYear, maxYear + 1);
    yearCheck(randomYear);
        System.out.println("Задание N 2");
    int currentYear = LocalDate.now().getYear();
    int num1 = 0;
    int num2 = 1;
    int  operatingSystem = Math.random() < 0.5 ? num1 : num2;
    weRecommendInstallingTheApplication(currentYear, operatingSystem);
        System.out.println("Задание N 3");
    int deliveryDistance = 20;
    calculateDeliveryDays(deliveryDistance);
    }
}
