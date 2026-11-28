import java.util.Arrays;
import java.util.Scanner;
import java.util.Locale;



public class Lesson_9_StringBuilder {
    public static void main(String[] args) {


/*        String str = "Привет и ещё что-то";
        System.out.println(str);
        System.out.println(str.length());
        System.out.println(str.charAt(3));

        System.out.println(str.contains("Вет"));
        System.out.println(str.toUpperCase());
        System.out.println(str.toUpperCase().contains("ВЕТ"));

        System.out.println(str.indexOf("х"));

        System.out.println(str.substring(7));

        */





/*        Scanner sc = new Scanner(System.in);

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

        System.out.println(firstName.charAt(0));
        System.out.println(patronymic.charAt(0));

//Результат:
        System.out.println();
        System.out.println("ФИО: " + surname + " " + firstName.charAt(0) + "." + patronymic.charAt(0) + ".");
        System.out.println("Длина фамилии: " + surname.length());*/


        Scanner sc = new Scanner(System.in);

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
