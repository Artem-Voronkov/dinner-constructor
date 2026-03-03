package ru.practicum.dinner;

import java.util.Scanner;

public class Application {
    static DinnerConstructor dinnerConstructor = new DinnerConstructor();
    static Scanner scanner = new Scanner(System.in);
    static MenuDisplay menuDisplay= new MenuDisplay();
    static ComboGenerator comboGenerator = new ComboGenerator(scanner, dinnerConstructor);
    static DishInput dishInput = new DishInput(scanner, dinnerConstructor);

public void run() {

        while (true) {
            menuDisplay.printMenu();
            String command = scanner.nextLine();

            switch (command) {
                case "1":
                    dishInput.addNewDish();
                    break;
                case "2":
                    comboGenerator.generateDishCombo();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Неизвестная команда. Попробуйте ещё раз.");
            }
        }
    }
}

