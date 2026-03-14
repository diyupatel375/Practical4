public class  PatternProgram{
public static void main(String[] args) {
for (int i = 1; i <= 5; i++) {
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
System.out.println();

}
int num = 1;
int[] rows = {5, 4, 3, 2, 1};
for (int r : rows) {
for (int j = 1; j <= r; j++) {
System.out.print(num);
num++;
if (num > 9) {
num = 1;
}
}
System.out.println();
}
}
}