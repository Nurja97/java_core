public class Lesson_8 {

    static boolean isPrime(int n) {
            if (n < 2) return false;
            for (int d = 2; d * d <= n; d++) {
                if (n % d == 0) return false;
            }
            return true;
        }



    public static void main(String[] args) {

        for (int i = 2; i <= 100; i++) {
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
}
