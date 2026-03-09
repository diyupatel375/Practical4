public class CombinedPyramid {

    public static void main(String[] args) {

        // 1. Inverted Right Half Pyramid (Number Pattern)
        System.out.println("Inverted Right Half Pyramid:\n");

        int rows = 5;
        int num = 1;

        for (int i = rows; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;

                if (num > 9) {
                    num = 1;
                }
            }

            System.out.println();
        }

        // 2. Full Pyramid (Star Pattern)
        System.out.println("\nFull Pyramid:\n");

        int starRows = 5;

        for (int i = 1; i <= starRows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}