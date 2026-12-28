import java.util.*;

public class Question5 {
  public static String RotateString(String s, int n) {
    n = n % s.length();
    char[] str = s.toCharArray();

    rotate(str, 0, s.length() - 1);
    rotate(str, 0, n - 1);
    rotate(str, n, s.length() - 1);

    return new String(str);
  }

  public static void rotate(char[] str, int i, int j) {

    while (i < j) {
      char temp = str[i];
      str[i] = str[j];
      str[j] = temp;
      i++;
      j--;
    }
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    int n = sc.nextInt();

    System.out.println(RotateString(str, n));
  }
}
