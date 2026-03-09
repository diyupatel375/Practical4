import java.util.ArrayList;

public class EvenNumber {
    public static void main(String[] args) {

        ArrayList<Integer> evenList = new ArrayList<>();
        ArrayList<Integer> oddList = new ArrayList<>();

        int evenSum = 0;
        int oddSum = 0;

        for (int i = 1; i <= 100; i++) {

            if (i % 2 == 0) {
                evenList.add(i);
                evenSum += i;
            } else {
                oddList.add(i);
                oddSum += i;
            }
        }

        // Even min & max
        int evenMin = evenList.get(0);
        int evenMax = evenList.get(evenList.size() - 1);

        // Odd min & max
        int oddMin = oddList.get(0);
        int oddMax = oddList.get(oddList.size() - 1);

        System.out.println("Even Numbers List: " + evenList);
        System.out.println("Minimum Even Number: " + evenMin);
        System.out.println("Maximum Even Number: " + evenMax);
        System.out.println("Sum of Even Numbers: " + evenSum);

        System.out.println("\nOdd Numbers List: " + oddList);
        System.out.println("Minimum Odd Number: " + oddMin);
        System.out.println("Maximum Odd Number: " + oddMax);
        System.out.println("Sum of Odd Numbers: " + oddSum);
    }
}