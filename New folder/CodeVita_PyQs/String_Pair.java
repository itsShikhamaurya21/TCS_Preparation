import java.util.*;

class String_Pair {
  public static String StringPair(int x) {
    String[] ones = { "zero", "one", "two", "three", "four", "five", "Six", "Seven", "Eight", "Nine", "Ten", "eleven",
        "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "eighteen", "Nineteen" };
    String tens[] = { "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "eighty", "Ninety" };
    String str = "";
    if (x == 100) {
      return "hundred";
    }
    if (x < 20) {
      return ones[x];
    }

    int first = x / 10;
    int second = x % 10;
    if (second == 0) {
      return tens[first];
    }
    return tens[first] + " " + ones[second];

  }

  public static String[] NumToString(int arr[]) {
    String numToString[] = new String[arr.length];
    for (int i = 0; i < arr.length; i++) {
      numToString[i] = StringPair(arr[i]);
    }
    return numToString;
  }

  public static int[] VowelCount(String arr[]) {
    int vowelCount[] = new int[arr.length];
    for (int i = 0; i < arr.length; i++) {
      int count = 0;
      for (int j = 0; j < arr[i].length(); j++) {
        if (arr[i].charAt(j) == 'a' || arr[i].charAt(j) == 'e' || arr[i].charAt(j) == 'i' || arr[i].charAt(j) == 'o'
            || arr[i].charAt(j) == 'u') {
          count++;
        }
        vowelCount[i] = count;
      }

    }
    return vowelCount;
  }

  public static int SumCount(String arr[]) {
    int sum = 0;
    int count[] = VowelCount(arr);
    for (int i = 0; i < arr.length; i++) {
      sum = sum + count[i];
    }
    return sum;
  }

  public static int Pair(int arr[], int sum) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {

        if (arr[i] + arr[j] == sum) {
          count++;
        }
      }
    }

    return count;
  }

  public static void returnAns(int ans) {
    System.out.println(StringPair(ans));
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int x = sc.nextInt();
    // System.out.println(StringPair(x));
    int NumToString[] = new int[x];
    for (int i = 0; i < x; i++) {
      NumToString[i] = sc.nextInt();
    }
    String result[] = NumToString(NumToString);
    for (int i = 0; i < result.length; i++) {
      System.out.print(result[i] + " ");
    }

    int count[] = VowelCount(result);
    for (int i = 0; i < count.length; i++) {
      System.out.print(count[i] + " ");
    }
    System.out.println(SumCount(result));
    System.out.println(Pair(NumToString, SumCount(result)));
    returnAns(Pair(NumToString, SumCount(result)));
  }
}