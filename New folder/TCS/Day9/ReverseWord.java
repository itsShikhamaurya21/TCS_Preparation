
import java.util.Scanner;

public class ReverseWord {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();

    String s = "";
    String word = "";
    for (int j = 0; j < str.length(); j++) {
      if (str.charAt(j) != ' ') {
        word = str.charAt(j) + word;
      } else {
        s = s + word + " "; 
        word = "";
      }
    }
    s = s + word;
    System.out.println(s);
  }
}
