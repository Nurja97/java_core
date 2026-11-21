public class Lesson_6_for_while_do {
    public static void main(String[] args) {


        //***********Lesson_6****************

 /*       Scanner scanner = new Scanner(System.in);
        System.out.println("Введите порядковый номер дня недели (1...7): ");
        int i = Integer.parseInt(scanner.nextLine());


        //int i = 4;
        String week_day_name = switch (i) {
            case 1:
                System.out.println("Понедельник");
                break;
            case 2:
                System.out.println("Вторник");
                break;
            case 3:
                System.out.println("Среда");
                break;
            default:
                System.out.println("Секция по умолчанию");

                */

/*            case 1 ->   "Понедельник";
            case 2 ->   "Вторник";
            case 3 ->   "Среда";
            case 4 ->   "Четверг";
            case 5 ->   "Пятница ";
            case 6 ->   "Суббота ";
            case 7 ->  "Воскресенье";
            default -> "Значение введенр не верно!";

        };

        System.out.println(week_day_name);
        */

/*      int sum = 0;
        int min = 1;
        int max = 10;

        for (int i = min; i <= max; i++) {
            // System.out.println("Значение переменной i = " + i);
            sum += i;


        }

        System.out.println("Сумма чисел от: " + min + " до: " + max + " равно: " + sum);*/

/*      Scanner scanner = new Scanner(System.in);
        String choice;
        int a = 0;
        int b = 0;
        int result = 0;

        do {
            System.out.print("'+' - Сложить, '-' - Отнять, '*' - Умножить, '/' - Разделить, '0' - Выход. Введите оператор: ");
            choice = scanner.nextLine();
            if (!"0".equals(choice)) {
                System.out.print("Введите первое число: ");
                a = Integer.parseInt(scanner.nextLine());

                System.out.print("Введите второе число: ");
                b = Integer.parseInt(scanner.nextLine());

                result = switch (choice){
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> a / b;
                    default -> 0;
                };

                System.out.println("Результат выполнения: " + result);

            }

        }
        while (!"0".equals(choice));*/


        //int i = 4;
/*        String week_day_name = switch (i) {
        case 1 ->   "Сложение";
        case 2 ->   "Вычитание";
        case 3 ->   "Умножение";
        case 4 ->   "Деление";
        case 0 ->   "Выход ";
        default -> "Значение введенр не верно!";*/
    }
}
