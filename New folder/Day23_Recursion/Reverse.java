
public class Reverse {
  public static void reverse(int n, int rev) {
    if (n == 0) {
      System.out.println(rev);
      return;
    }
    reverse(n / 10, (rev * 10 + n % 10));

  }

  public static void main(String args[]) {
    int n = 2345;
    reverse(n, 0);
  }
}
