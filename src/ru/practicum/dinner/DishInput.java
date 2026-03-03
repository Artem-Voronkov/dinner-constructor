package ru.practicum.dinner;

import java.util.Scanner;

public class DishInput {
    private final Scanner scanner;
    private final DinnerConstructor dinnerConstructor;

    DishInput(Scanner scaner, DinnerConstructor dinerConstructor){
        scanner = scaner;
        dinnerConstructor = dinerConstructor;
    }

    public void addNewDish() {
        System.out.println("Введите тип блюда:");
        String dishType = scanner.nextLine();
        System.out.println("Введите название блюда:");
        String dishName = scanner.nextLine();

        dinnerConstructor.addNewDish(dishType, dishName);
        System.out.println("Блюдо успешно добавлено!");
        // добавьте новое блюдо, с помощью метода DinnerConstructor addNewDish
    }
}
