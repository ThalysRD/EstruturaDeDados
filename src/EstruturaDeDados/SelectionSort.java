package EstruturaDeDados;

import java.util.Random;

public class SelectionSort {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100);
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        selectionSort(numbers);
        System.out.println("Array ordenado:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    public static void selectionSort(int[] listNumbers) {
        int menorIndex, aux;
        for (int i = 0; i < listNumbers.length; i++) {
            menorIndex = i;
            for (int j = i + 1; j < listNumbers.length; j++) {
                if (listNumbers[j] < listNumbers[menorIndex]) {
                    menorIndex = j;
                }
            }
            aux = listNumbers[menorIndex];
            listNumbers[menorIndex] = listNumbers[i];
            listNumbers[i] = aux;
        }
    }
}
