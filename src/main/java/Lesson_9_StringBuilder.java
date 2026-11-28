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

        System.out.println(firstName.charAt(0));
        System.out.println(patronymic.charAt(0));

//Результат:
        System.out.println();
        System.out.println("ФИО: " + surname + " " + firstName.charAt(0) + "." + patronymic.charAt(0) + ".");
        System.out.println("Длина фамилии: " + surname.length());



    }
}
