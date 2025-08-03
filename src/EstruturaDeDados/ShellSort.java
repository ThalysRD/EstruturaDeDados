package EstruturaDeDados;

import java.util.Random;

public class ShellSort {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100);
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        shellSort(numbers);
        System.out.println("Array ordenado:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    public static void shellSort(int[] listNumbers) {
        int h = 1;
        int n = listNumbers.length;
        while (h < n) {
            h = h * 3 + 1;
        }
        h = (int) Math.floor(h / 3);
        int current, j;
        while (h > 0) {
            for (int i = h; i < n; i++) {
                current = listNumbers[i];
                j = i;
                while (j >= h && listNumbers[j - h] > current) {
                    listNumbers[j] = listNumbers[j - h];
                    j = j - h;
                }
                listNumbers[j] = current;
            }
            h = h / 2;
        }
    }
}
