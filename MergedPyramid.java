public class MergedPyramid {
    public static void main(String[] args) {

        int rows = 5;

        // 1️⃣ Star Reverse Pyramid
        System.out.println("Star Reverse Pyramid:");

        for (int i = rows; i >= 1; i--) {

            for (int space = 0; space < rows - i; space++) {
                System.out.print(" ");
            }

            for (int star = 1; star <= i; star++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // 2️⃣ Alphabet Full Pyramid
        System.out.println("\nAlphabet Full Pyramid:");

        for (int i = 1; i <= rows; i++) {

            char ch = 'A';

            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
                ch++;
            }

            System.out.println();
        }
    }
}