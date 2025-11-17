import java.util.Scanner;
public class Lab8Task1 {
   public static int sumDigits (long n) {
   int sumDigits = 0;
   while (n != 0 ) {
   long digit = n % 10; 
   n = n / 10;
   sumDigits += digit;
}
   return sumDigits;
}
   public static void reverse (int number) {
   int reverse;
   while (number != 0) {
   reverse = number % 10;
   System.out.print(reverse);
   number = number/10;
}
}
   public static void main (String [] args) {
   Scanner sc = new Scanner(System.in);
   System.out.print("Enter a number to get sum of its digits: ");
   long n = sc.nextLong();
   System.out.println("The sum of" + n +" is: " +sumDigits(n) );

   System.out.print("Enter a number to get its reverse: ");
   int number = sc.nextInt();
   reverse(number);
   sc.close();
}
}
   
   