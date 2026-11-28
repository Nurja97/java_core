import java.util.Scanner;

public class Lesson_8_method {

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) return false;
        }
        return true;
    }


    // 1. Сумма
    static int sum_m(int[] arr) {
        int result = 0;

        for (int num : arr) {
            result += num;
        }
        return result;
    }


    // 2. Среднее
    static double avg_m(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        return (double) sum_m(arr) / arr.length;
    }

    // 3. Min число
    static int min_m(int[] arr) {
        if (arr.length == 0) {
            System.out.println("Массив пуст");
        }
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min)
                min = arr[i];
        }
        ///  System.out.println("Minimal: " + min);
        return min;
    }


    // 4. Проверка наличия элемента
    static boolean contains(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }




    public static void main(String[] args) {

/*        for (int i = 2; i <= 100; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }



                String text = "aaabbc";

                int a = 0;
                int b = 0;
                int c = 0;

                for (int i = 0; i < text.length(); i++) {
                    char letter = text.charAt(i);

                    if (letter == 'a') {
                        a++;
                    } else if (letter == 'b') {
                        b++;
                    } else if (letter == 'c') {
                        c++;
                    }
                }

                System.out.println("a: " + a);
                System.out.println("b: " + b);
                System.out.println("c: " + c);

    }
}*/

        int[] arr = {10, 88, 7, 11, 50};

        System.out.println("Сумма: " + sum_m(arr));

        System.out.println("Среднее: " + avg_m(arr));

        System.out.println("Минимальное число: " + min_m(arr));

        System.out.println("Содержит число: " + contains(arr, 11));


    }
}
