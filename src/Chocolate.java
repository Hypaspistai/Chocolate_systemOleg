import java.util.InputMismatchException;
import java.util.Scanner;
public class Chocolate {
    public static void main(String[] args) {
        /**
         * int money = 15; // Общее количество денег у покупателя (в $)
         * int price = 1; // Стоимость одной шоколадки
         * int wrap = 3; // Количество обёрток, необходимое для получения одной шоколадки
         * int quantityChocolate = money / price; // Общее количество шоколадок, приобретённых за деньги
         * int quantityWrapper = quantityChocolate / wrap; // Общее количество шоколадок, приобретённых за обёртки
         * int allChocolate = quantityChocolate + quantityWrapper; // Общее количество приобретённых шоколадок
         * System.out.println("Количество приобретённых шоколадок: " +allChocolate);
         */
        while (true) {
            try {
                System.out.print("\u001B[35m" + "Введите '1' для начала вычислений; введите '0' для выхода из программы: " + "\u001B[0m");
                Scanner numbers = new Scanner(System.in);
                int input = numbers.nextInt();
                if (input == 1) {
                    System.out.print("\u001B[34m" + "Введите общее количество имеющихся у покупателя денег: " + "\u001B[0m");
                    int money = numbers.nextInt();
                    System.out.print("\u001B[34m" + "Введите стоимость одной шоколадки: " + "\u001B[0m");
                    int price = numbers.nextInt();
                    System.out.print("\u001B[34m" + "Введите количество обёрток, необходимое для получения одной шоколадки: " + "\u001B[0m");
                    int wrap = numbers.nextInt();
                    int allChocolate = money / price / wrap + (money / price);
                    System.out.println("\u001B[36m" + "Общее количество приобретённых шоколадок: " + money + " / " + price + " / " + wrap + " + ( " + money + " / " + price + " ) = " + allChocolate + "\u001B[0m");
                    System.out.println("\u001B[32m" + "Ответ: " + allChocolate+ "\u001B[0m");
                }
                else if (input == 0) {
                    System.out.println("\u001B[33m" + "Выход из программы..." + "\u001B[0m");
                    return;
                }
                else {
                    System.out.println("\u001B[31m" + "Ошибка: некорректный ввод! Введите корректные значения!" + "\u001B[0m");
                }
            }
            catch (InputMismatchException e) {
                    System.out.println("\u001B[31m" + "Ошибка: некорректный ввод! Введите корректные значения!" + "\u001B[0m");
            }
        }
    }
}