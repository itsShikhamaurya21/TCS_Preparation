import java.util.*;

public class ReverseWords {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    String s[] = str.trim().split("\\s+");
    for (int i = s.length - 1; i >= 0; i--) {
      System.out.print(s[i]);
      if (i > 0) {
        System.out.print(" ");
      }
    }
  }
}
