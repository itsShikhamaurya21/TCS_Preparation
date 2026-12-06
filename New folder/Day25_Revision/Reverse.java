import java.util.Scanner;

public class Reverse {
  public static void reverse(String str) {
    int n = str.length();

    int i = n - 1;
    String res = " ";
    while (i >= 0) {
      while (i >= 0 && str.charAt(i) == ' ') {
        i--;
      }
      String s = "";
      while (i >= 0 && str.charAt(i) != ' ') {
        s = str.charAt(i) + s;
        i--;

      }

      if (!s.isEmpty()) {
        if (!res.isEmpty()) {
          res = res + " ";
        }
        res = res + s;
      }
    }
    System.out.println(res);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    reverse(s);
  }
}
