
public class GCD {
  public static int gcd(int a, int b) {
    // int factor = 1;
    // for (int i = 2; i <= Math.min(a, b); i++) {
    // if (a % i == 0 && b % i == 0) {
    // factor = i;
    // }
    // }
    // System.out.println(factor);
    return helper(Math.min(a, b), Math.max(a, b));
  }

  public static int helper(int a, int b) {
    if (b % a == 0)
      return a;
    return gcd(b % a, a);
  }

  public static void main(String args[]) {
    int a = 12;
    int b = 16;
    // gcd(a, b);
    System.out.println(gcd(a, b));
  }
}
