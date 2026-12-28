import java.util.Scanner;

public class RomanNumber {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    String roman[] = { "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XX", "XXX", "XL", "L", "LX", "LXX",
        "LXXX", "XC", "C" };
    int num[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
    String ans = "";
    for (int i = num.length - 1; i >= 0; i--) {
      while (n >= num[i]) {
        ans = ans + roman[i];
        n = n - num[i];
      }
    }
    System.out.println(ans);
  }
}
