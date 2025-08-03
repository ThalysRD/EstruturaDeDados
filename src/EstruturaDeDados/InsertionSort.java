package EstruturaDeDados;

import java.util.Random;

public class InsertionSort {
    public static void main(String[] args) {
        int[] numbers = new int[3];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(10);
        }

        for (int number : numbers) {
            System.out.println(number);

        }
        insertionSort(numbers);
        System.out.println("Array ordenado:");
        for (int number : numbers) {
            System.out.println(number);
        }

    }

    public static void insertionSort(int[] listNumbers) {
        for (int i = 1; i < listNumbers.length; i++) {
            int current = listNumbers[i];
            int j = i - 1;
            while (j >= 0 && listNumbers[j] > current) {
                listNumbers[j + 1] = listNumbers[j];
                j--;
            }
            listNumbers[j + 1] = current;
        }
    }
}
