import java.util.*;

public class LeapYear {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    if (n % 400 == 0 || (n % 4 == 0 && n % 100 != 0)) {
      System.out.print("Leap year");
    } else {
      System.out.println("Non leap year");
    }
  }
}
