import java.util.Scanner;
import java.util.Locale;
import java.util.Random;




public class Homeworks {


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
        static boolean contains_m(int[] arr, int target) {
            for (int num : arr) {
                if (num == target) {
                    return true;
                }
            }
            return false;
        }






    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

/*
        //***Lesson_2***


        //1.
        System.out.println("\n1.:");
        String name = "Nurzhamal";
        int age = 29;
        double height = 166;
        double weight = 57.5;
        boolean isStudent = false;

        int t = age + 7;

        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age + " and " + t);
        System.out.println("Рост: " + height);
        System.out.println("Вес: " + weight);
        System.out.println("Студент: " + isStudent);


        //2.
        System.out.println("\n2.:");
        byte b2 = Byte.MIN_VALUE;
        byte b3 = Byte.MIN_VALUE;

        System.out.println("byte:");
        System.out.println("Min: " + b2);
        System.out.println("Max: " + b3);

        System.out.println("\nshort:");
        System.out.println("Min: " + Short.MIN_VALUE);
        System.out.println("Max: " + Short.MAX_VALUE);

        System.out.println("\nint:");
        System.out.println("Min: " + Integer.MIN_VALUE);
        System.out.println("Max: " + Integer.MAX_VALUE);

        System.out.println("\nlong:");
        System.out.println("Min: " + Long.MIN_VALUE);
        System.out.println("Max: " + Long.MAX_VALUE);

        System.out.println("\nfloat:");
        System.out.println("Min: " + Float.MIN_VALUE);
        System.out.println("Max: " + Float.MAX_VALUE);

        System.out.println("\ndouble:");
        System.out.println("Min: " + Double.MIN_VALUE);
        System.out.println("Max: " + Double.MAX_VALUE);


        //3.
        System.out.println("\n3.:");
        int i = Integer.MAX_VALUE;
        i = i + 1;
        System.out.println(i);

        //4.
        System.out.println("\n4.:");
        int a = 7;
        int b = 8;
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a + " " + b);
        System.out.println('a' + " " + 'b');
*/



        //***Lesson_3***


 /*       //1.
        System.out.println("\n1:");
        int number = 472;
        int first = number / 100;          // результат: 4
        int second = number % 10;            // результат: 2
        int third = (number / 10) % 10;    // результат: 7

        int sum = first + second + third;   // результат: 4 + 7 + 2
        System.out.println("Сумма цифр: " + sum);


        //2.
        System.out.println("\n2.:");
        int totalSeconds = 3725;

        int hours = totalSeconds / 3600;           // 1
        int minutes = (totalSeconds % 3600) / 60;  // 2
        int seconds = totalSeconds % 60;           // 5

        System.out.printf("Время: %02d:%02d:%02d%n", hours, minutes, seconds); //Время: 01:02:05


        //3.
        System.out.println("\n3.:");
        int a_3 = 10;
        double b_3 = a;
        System.out.println("Неявное приведение: " + b_3);

        double price = 9.99;
        int cut = (int) price;  // дробная часть отбрасывается, результат 9
        System.out.println("Явное приведение: " + cut);

        long rounded = (long)Math.round(price); // округление
        System.out.println("Math.round: " + rounded);

        int half = 5 / 2;
        double full = 5 / 2.0;
        System.out.println("5 / 2: " + half); // дробная часть отбрасывается: 2
        System.out.println("5 / 2: " + full); // результат дробный: 2.5
*/



        //***Lesson_4***

/*        //1.
        System.out.print("Введите имя: ");
        String userName = scanner.nextLine();

        System.out.print("Введите год рождения: ");
        if (scanner.hasNextInt()) {
            int age_2 = scanner.nextInt();
            System.out.println("Привет, " + userName
                    + ", твой возраст: " + (2026 - age_2));
        } else {
            System.out.println("Введите число цифрами");
        }


        //2.
        //  Scanner scanner = new Scanner(System.in);
        System.out.println("Введите балл: ");

        Integer i_2;
        if (scanner.hasNextInt()) {
            int point = scanner.nextInt();

            if (point < 0 || point > 100) {
                System.out.println("Ошибка: Баллы должны быть от 0 до 100.");
            } else if (point > 89) {
                i_2 = 5;
                System.out.println(i_2);
            } else if (point > 74) {
                i_2 = 4;
                System.out.println(i_2);
            } else if (point > 59) {
                i_2 = 3;
                System.out.println(i_2);
            } else {
                i_2 = 2;
                System.out.println(i_2);
            }
        } else {
            System.out.println("Ошибка: Введите целое число.");
        }*/


        //3.
        //Scanner scanner = new Scanner(System.in);
//        System.out.println("Введите первое число: ");
//        double a = scanner.nextDouble();
//
//        System.out.println("Введите второе число: ");
//        double b = scanner.nextDouble();
//
//        System.out.println("Введите операцию (+, -, *, /): ");
//        String c = scanner.next();
//
//        if ( c.equals("/")) {
//            if (a == 0 || b == 0) {
//                System.out.println("Ошибка: число не должно быть равно 0");
//            } else  System.out.println("Результат: " + (a / b));
//        } else if (c.equals("*")){
//            System.out.println("Результат: " + (a * b));
//        } else if ( c.equals("+")) {
//            System.out.print("Результат: " + (a + b));
//        } else if (c.equals("-")){
//            System.out.println("Результат: " + (a - b));
//        }



        //Lesson_6_for_while_do************

        //1.

/*
        Scanner sc = new Scanner(System.in);

        int count = 0;
        int sum = 0;
        int avg = 0;

        while (true) {
            System.out.println("Введите число (0-выход): ");
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            count++;
            sum += n;
        }

        if (count > 0) {
            System.out.println("Среднее число: " + sum / count);
            System.out.println("Сумма: " + sum);
            System.out.println("Кол-во: " + count);
        }
*/


        //2.
/*

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int num = rand.nextInt(100) + 1;
        int user;
        int count =0;

        System.out.println("Угадайте число от 1 до 100!");

        do {
            System.out.println("Введите число: ");
            user = sc.nextInt();
            count ++;

            if (user > num) {
                System.out.println("меньше!");
            } else if (user < num) {
                System.out.println("больше!");
            } else {
                System.out.println("Угадали!");
            }
        }  while (user != num);

        System.out.println("Кол-во попыток: " + count);
*/






        //Lesson_8_methods************

        //1.

        int[] arr = {10, 88, 7, 11, 50};

        System.out.println("Сумма: " + sum_m(arr));

        System.out.println("Среднее: " + avg_m(arr));

        System.out.println("Минимальное число: " + min_m(arr));

        System.out.println("Содержит число: " + contains_m(arr, 11));

        //2.






    //Lesson_9_StringBuilder************


        //1.
        Scanner sc = new Scanner(System.in);

        // String fio
        System.out.println("Введите ФИО: ");
        String fio = sc.nextLine();
        //String fio = "Иванов Сергей Александрович";

        System.out.println(fio);
        System.out.println(fio.trim());

        String[] name = fio.split(" ");
        //System.out.println(name[0].toUpperCase());
        String surname = name[0].toUpperCase();
        String firstName = name[1];
        String patronymic = name[2];

        //System.out.println(firstName.charAt(0));
        //System.out.println(patronymic.charAt(0));

//Результат:
        System.out.println();
        System.out.println("ФИО: " + surname + " " + firstName.charAt(0) + "." + patronymic.charAt(0) + ".");
        System.out.println("Длина фамилии: " + surname.length());




        //2.
        //Scanner sc = new Scanner(System.in);

        System.out.println("Введите предложение: ");
        String sentence = sc.nextLine();

        //Я изучаю язык программирования
        System.out.println(sentence);
        System.out.println(sentence.trim().replaceAll(" ", ""));
        String[] words = sentence.split(" ");

        int count = 0;
        String s = sentence.trim().replaceAll(" ", "");
        for (int i = 0; i < s.length(); i++) {
            if ("аеёиоуыэюя".indexOf(s.charAt(i)) >= 0) count++;
        }
        System.out.println(count);


        String longest = words[0];
        String shortest = words[0];
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
            if (w.length() < shortest.length()) {
                shortest = w;
            }

        }
        System.out.println(longest);
        System.out.println(shortest);


        //Результат:
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("Количество слов: " + words.length);
        System.out.println("Количество символов без пробелов: " + sentence.trim().replaceAll(" ", "").length());
        System.out.println("Количество гласных: " + count);
        System.out.println("Самое длинное слово: " + longest);
        System.out.println("Самое короткое слово: " + shortest);
    }
}