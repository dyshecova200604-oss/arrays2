//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача1");

        int[] expenses = {5000, 2000, 3500, 3000, 2500};
        int total = 0;
        for (int expense : expenses) {
            total += expense;
        }
        System.out.println("Сумма трат за месяц составила " + total + " рублей.");
        System.out.println("Задача2");
        int minExpense = expenses[0];
        int maxExpense = expenses[0];

        for (int expense : expenses) {
            if (expense < minExpense) {
                minExpense = expense;
            }
            if (expense > maxExpense) {
                maxExpense = expense;
            }
        }

        System.out.println("Минимальная сумма трат за неделю составила " + minExpense + " рублей.");
        System.out.println("Максимальная сумма трат за неделю составила " + maxExpense + " рублей.");
        System.out.println("Задача3");
        int[] expenses1 = {5000, 2000, 3500, 3000, 2500};
        int totalExpenses = 0;

        for (int expense1 : expenses) {
            totalExpenses += expense1;
        }
        // Количество недель в месяце
        int numberOfWeeks = 4;
        double averageExpenses = (double) totalExpenses / numberOfWeeks;

        System.out.printf("Средняя сумма трат за месяц составила %.2f рублей.%n", averageExpenses);
        System.out.println("Задача4");
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I' };

        int left = 0;
        int right = reverseFullName.length - 1;

        while (left < right) {
            char temp = reverseFullName[left];
            reverseFullName[left] = reverseFullName[right];
            reverseFullName[right] = temp;
            left++;
            right--;
        }
        System.out.println(new String(reverseFullName));
        }
    }

