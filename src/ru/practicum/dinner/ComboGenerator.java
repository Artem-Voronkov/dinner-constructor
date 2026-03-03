package ru.practicum.dinner;

import java.util.ArrayList;
import java.util.Scanner;

public class ComboGenerator {
    private final Scanner scanner;
    private final DinnerConstructor dinnerConstructor;

    ComboGenerator(Scanner scaner, DinnerConstructor dinerConstructor) {
        scanner = scaner;
        dinnerConstructor = dinerConstructor;
    }

    public void generateDishCombo() {
        System.out.println("Начинаем конструировать обед...");

        System.out.println("Введите количество наборов, которые нужно сгенерировать:");
        int numberOfCombos = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        System.out.println("Вводите типы блюда, разделяя символом переноса строки (enter). Для завершения ввода введите пустую строку");

        ArrayList<String> selectedTypes = new ArrayList<>();
        String nextItem = scanner.nextLine();

        while (!nextItem.isEmpty()) {
            if (dinnerConstructor.checkType(nextItem)) {
                selectedTypes.add(nextItem);
            } else {
                System.out.println("Такой тип блюд мы ещё не умеем готовить. Попробуйте что‑нибудь другое!");
            }
            nextItem = scanner.nextLine();
        }

        ArrayList<ArrayList<String>> generatedCombos =
                dinnerConstructor.generateCombos(numberOfCombos, selectedTypes);

        for (int i = 0; i < numberOfCombos; i++) {
            System.out.println("Комбо " + (i + 1));
            System.out.println(generatedCombos.get(i));
        }
    }
}
