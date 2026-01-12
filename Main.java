//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1 ");

        int clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else  {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        System.out.println("Задача 2 ");

        int clientDeviceYear = 2014;
        if (clientDeviceYear >= 2015 && clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientDeviceYear < 2015 && clientOS == 0) {
            System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < 2015 && clientOS == 1) {
            System.out.println("Установите облегчённую версию приложения для Android по ссылке");
        }

        System.out.println("Задача 3 ");

        int year = 2025;
        if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");

            System.out.println("Задача 4");

            int deliveryDistance = 95;
            if (deliveryDistance <= 20) {
                System.out.println("Доставка сутки");
            } else if
            (deliveryDistance > 20 && deliveryDistance <= 60) {
                System.out.println("Доставка 2 суток");
            } else if
            (deliveryDistance > 60 && deliveryDistance <= 100) {
                System.out.println("Доставка 3 суток");
            } else {
                System.out.println("Доставки нет");
            }
            System.out.println("Задача 5");

            int monthNumber = 12;
            if (monthNumber < 1 || monthNumber > 12) {
            } else {
                switch (monthNumber) {
                    case 12:
                    case 1:
                    case 2:
                        System.out.println(" зима");
                        break;
                    case 3:
                    case 4:
                    case 5:
                        System.out.println("весна");
                        break;
                    case 6:
                    case 7:
                    case 8:
                        System.out.println(" лето");
                        break;
                    case 9:
                    case 10:
                    case 11:
                        System.out.println("осень");
                        break;
                }
                System.out.println("end");
            }
        }
    }
}






