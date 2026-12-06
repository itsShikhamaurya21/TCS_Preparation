// package Day23_Recursion;

public class Power {
  public static int power(int a, int b) {
    if (b == 0)
      return 1;
    // return a * power(a, b - 1);
    int ans = power(a, b / 2) * power(a, b / 2);
    if (b % 2 == 0) {
      return ans;
    } else {
      return a * ans;
    }
  }

  public static void main(String args[]) {
    int a = 5;
    int b = 5;
    // power(a, b);
    System.out.println(power(a, b));
  }
}
