import java.util.*;

public class Question3 {
  public static String reverseWords(String str) {
    String[] words = str.split(" ");
    StringBuilder ans = new StringBuilder();

    for (String word : words) {
      for (int i = word.length() - 1; i >= 0; i--) {
        ans.append(word.charAt(i));
      }
      ans.append(" ");
    }

    return ans.toString().trim();
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String n = sc.nextLine();
    System.out.println(reverseWords(n));

  }

}
