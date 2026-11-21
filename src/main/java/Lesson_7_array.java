import java.util.Scanner;


public class Lesson_7_array {
    public static void main(String[] args) {


        //***********Lesson_6****************

       /* for (int row = 1; row <= 3; row++) {

            for (int col = 1; col <= 4; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }*/



       /* for (int i = 1; i <= 7; i++) {
            if (i == 3) continue;
            if (i == 6) break;
            System.out.println(i + " ");

    }*/

/*        int[] scores = {95, 10, 20};

       // int[] scores2 = new int[3];

        System.out.println("Значение массива = " + scores[2]);
        System.out.println("toString массива = " + scores.toString());
        System.out.println("Length массива = " + scores.length);

        for (int i = 0; i < scores.length; i++){
            System.out.println(scores[i]);
        }

        for (int j : scores){
            System.out.println(j);
        }*/


/*
        int[] scores3 = {85, 92, 78, 64, 99};
        int sum = 0;
        int avg = 0;
        int max = 0;
        int maxIndex = 0;
        for (int i = 0; i < scores3.length; i++){
            sum += scores3[i];
            avg = sum / scores3.length;

            if (scores3[i] > max){
                max = scores3[i];
                maxIndex = i;
            }
        }
        System.out.println("Сумма массива = " + sum);
        System.out.println("Среднее число массива = " + avg);
        System.out.println("Max число массива = " + max + ", Max индекс:" + maxIndex);
*/

/*

        int[] a = {10, 20, 30, 40, 50};
        int[] b = a;

        b[0] = 11;

        System.out.println("b[0]: " + b[0]);
        System.out.println("a[0]: " + a[0]);
*/

/*
        int[][] hall = new int[][]{
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for (int i = 0; i < hall.length; i++) {
            for (int j = 0; j < hall[i].length; j++) {
                System.out.print(hall[i][j] + " ");
            }
            System.out.println();
        }
*/





        /*Scanner scanner = new Scanner(System.in);

        // 0 - свободно, 1 - занято
        int[][] cinema = {
                {0, 0, 1, 0, 0},
                {0, 1, 1, 0, 0},
                {0, 0, 0, 0, 1},
                {1, 0, 0, 0, 0}
        };

        System.out.println("=== КИНОТЕАТР ===");

        // Показываем места
        for (int i = 0; i < cinema.length; i++) {

            System.out.print("Ряд " + (i + 1) + ": ");

            for (int j = 0; j < cinema[i].length; j++) {

                if (cinema[i][j] == 0) {
                    System.out.print("[ ] ");
                } else {
                    System.out.print("[X] ");
                }
            }

            System.out.println();
        }

        // Ввод данных
        System.out.print("\nВведите номер ряда: ");
        int row = scanner.nextInt();

        System.out.print("Введите номер места: ");
        int seat = scanner.nextInt();

        // Проверяем корректность ввода
        if (row < 1 || row > cinema.length
                ||                    seat < 1 || seat > cinema[0].length) {

            System.out.println("Ошибка! Такого места не существует.");

        } else {

            // Проверяем свободно ли место
            if (cinema[row - 1][seat - 1] == 0) {

                cinema[row - 1][seat - 1] = 1;

                System.out.println("Успешно! Место забронировано.");

            } else {

                System.out.println("Извините, это место уже занято.");

            }
        }

        // Показываем обновлённый зал
        System.out.println("\n=== ОБНОВЛЁННАЯ СХЕМА ЗАЛА ===");

        for (int i = 0; i < cinema.length; i++) {

            System.out.print("Ряд " + (i + 1) + ": ");

            for (int j = 0; j < cinema[i].length; j++) {

                if (cinema[i][j] == 0) {
                    System.out.print("[ ] ");
                } else {
                    System.out.print("[X] ");
                }
            }

            System.out.println();
        }

        scanner.close();

        */



        int [] arr = new int[4];
        Scanner scanner = new Scanner(System.in);


        for (int i = 0; i < arr.length; i++) {
            System.out.println("Введите число: ");
            int value = scanner.nextInt();
            arr[i] = value;
        }


        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min)
                min = arr[i];
        }
        System.out.println("Minimal: " + min);



    }
}
