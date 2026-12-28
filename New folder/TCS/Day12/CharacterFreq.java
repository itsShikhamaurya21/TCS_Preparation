import java.util.HashMap;
import java.util.Scanner;

public class CharacterFreq {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    HashMap<Character, Integer> map = new HashMap<>();
    for (int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      if (map.containsKey(ch)) {
        int freq = map.get(ch);
        map.put(ch, freq + 1);
      } else {
        map.put(ch, 1);
      }
    }
    for (char ch : map.keySet()) {
      System.out.println(ch + " : " + map.get(ch));
    }
  }
}
