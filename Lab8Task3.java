import java.util.Scanner;
  public class Lab8Task3 {
  public static void displaySortedNumbers (double num1, double num2, double num3) {
  double temp;
  if (num1>num2) {
  temp = num1;
  num1 = num2;
  temp = num2;
}
  if (num2>num3) {
  temp = num2;
  num2 = num3;
  temp = num3;
}
  if (num1>num2) {
  temp = num1;
  num1 = num2;
  temp = num2;
}
  System.out.println("Numbers in increasing order: " + num1 + " , " + num2 + " , " + num3);
}
  public static void main (String [] args) {
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter three numbers: ");
  double num1 = sc.nextDouble();
  double num2 = sc.nextDouble();
  double num3 = sc.nextDouble();
  displaySortedNumbers(num1,num2,num3);
  sc.close();
}
}
  