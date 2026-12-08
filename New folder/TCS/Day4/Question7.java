
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Question7 {
  public static int factorial(int n) {
    int fact = 1;
    for (int i = 1; i <= n; i++) {
      fact = fact * i;
    }
    return fact;
  }

  public static int stringpermutation(String str) {
    int fact = factorial(str.length());
    Map<Character, Integer> map = new HashMap<>();
    for (int i = 0; i < str.length(); i++) {
      if (map.containsKey(str.charAt(i))) {
        int freq = map.get(str.charAt(i));
        map.put(str.charAt(i), freq + 1);
      } else {
        map.put(str.charAt(i), 1);
      }
    }

    for (int values : map.values()) {
      fact = fact / factorial(values);
    }
    return fact;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    System.out.print(stringpermutation(str));
  }
}
