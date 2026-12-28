import java.util.Scanner;

public class LeftRotate {
  public static String rotate(String str, int k) {
    char arr[] = str.toCharArray();
    reverse(arr, 0, k - 1);
    reverse(arr, k, str.length() - 1);
    reverse(arr, 0, str.length() - 1);
    return new String(arr);
  }

  public static void reverse(char str[], int i, int j) {
    while (i < j) {
      char ch = str[i];
      str[i] = str[j];
      str[j] = ch;
      i++;
      j--;
    }
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    int k = sc.nextInt();

    System.out.println(rotate(str, k));
  }
}
