import java.util.Scanner;

class NewNumber {
  public static void number(double n) {
    int integer = (int) n;
    double fractional = n - integer;
    int rev = 0;
    while (integer > 0) {
      rev = rev * 10 + integer % 10;
      integer /= 10;
    }
    double num = rev + fractional;
    double newNum = num / 2;
    System.out.printf("%.2f", newNum);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    double x = sc.nextDouble();
    number(x);
  }
}