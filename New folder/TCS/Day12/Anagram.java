import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str1 = sc.nextLine();
    String str2 = sc.nextLine();
    if (str1.length() != str2.length()) {
      System.out.println("Not anagram");
      return;
    }
    char ch1[] = str1.toCharArray();
    char ch2[] = str2.toCharArray();

    Arrays.sort(ch1);
    Arrays.sort(ch2);

    if (Arrays.equals(ch1, ch2)) {
      System.out.print("Anagram");
    } else {
      System.out.println("Not anagram");
    }
  }
}
