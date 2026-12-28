import java.util.*;

public class LCMHCF {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    int temp = 0;
    for (int i = 1; i <= n; i++) {
      if (n % i == 0 && m % i == 0) {
        temp = i;
      }
    }
    int lcm = (n * m) / temp;
    System.out.println("LCM is " + lcm);
    System.out.println("HCF is " + temp);
  }
}
