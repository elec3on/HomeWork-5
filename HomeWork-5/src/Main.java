public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        // Объявляем переменную clientOS: 0 — iOS, 1 — Android
        int clientOS = 0; // Можно поменять значение на 0 или 1 для тестирования
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Неизвестная операционная система. Пожалуйста, проверьте настройки устройства.");
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Задача 2");
        // Объявляем переменные
        int clientDeviceYear = 2016; // Год выпуска устройства
        clientOS = 1;
        if (clientOS == 0 && clientDeviceYear < 2015) { // iOS
            System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015) { // Android
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегчённую версию приложения для Android по ссылке");
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Неизвестная операционная система. Пожалуйста, проверьте настройки устройства.");
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Задача 3");
        // Переменная для хранения года, можно подставить любое значение
        int year = 2021;
        // Проверяем, что год больше 1584
        if (year <= 1584) {
            System.out.println("Год должен быть больше 1584.");
        } else {
            // Проверяем условия високосного года:
            // - Делится на 400 → високосный
            // - Или делится на 4, но не делится на 100 → високосный
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                System.out.printf("%d год является високосным.%n", year);
            } else {
                System.out.printf("%d год не является високосным.%n", year);
            }
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Задача 4");
        // Переменная для хранения расстояния до клиента в км
        int deliveryDistance = 95;
        int deliveryDays;
        if (deliveryDistance <= 0) {
            System.out.println("Ошибка: расстояние должно быть положительным числом.");
        } else if (deliveryDistance <= 20) {
            deliveryDays = 1;
            System.out.println("Потребуется дней: " + deliveryDays);
        } else if (deliveryDistance <= 60) {
            deliveryDays = 2;
            System.out.println("Потребуется дней: " + deliveryDays);
        } else if (deliveryDistance <= 100) {
            deliveryDays = 3;
            System.out.println("Потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Доставка на расстояние более 100 км не осуществляется.");
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Задача 5");
        // Переменная для хранения номера месяца
        int monthNumber = 12;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону зима.");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону весна.");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону лето.");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону осень.");
                break;
            default:
                System.out.println("Ошибка: номер месяца должен быть от 1 до 12.");
                break;
        }
        System.out.println("-------------------------------------------------");
    }
}