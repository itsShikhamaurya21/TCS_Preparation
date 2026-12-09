import java.util.Arrays;
import java.util.Scanner;

public class Question9 {
  public static boolean validAnagrams(String str1, String str2) {
    if (str1.length() != str2.length()) {
      return false;
    } else {
      char[] arr1 = str1.toCharArray();
      char[] arr2 = str2.toCharArray();
      Arrays.sort(arr1);
      Arrays.sort(arr2);
      for (int i = 0; i < arr1.length; i++) {
        if (arr1[i] != arr2[i]) {
          return false;
        }
      }

    }
    return true;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str1 = sc.nextLine();
    String str2 = sc.nextLine();
    if (validAnagrams(str1, str2)) {
      System.out.println("Valid Anagrams");
    } else {
      System.out.println("Not Valid Anagrams");
    }
  }
}