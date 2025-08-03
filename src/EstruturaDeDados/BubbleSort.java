package EstruturaDeDados;

import java.util.Random;

public class BubbleSort {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100);
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        bubbleSort(numbers);

        System.out.println("Array ordenado:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    public static void bubbleSort(int[] listNumbers) {
        for (int i = 0; i < listNumbers.length; i++) {
            for (int j = i + 1; j < listNumbers.length; j++) {
                if (listNumbers[i] > listNumbers[j]) {
                    int aux = listNumbers[j];
                    listNumbers[j] = listNumbers[i];
                    listNumbers[i] = aux;
                }
            }
        }
    }
}
