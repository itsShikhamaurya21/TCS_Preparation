import java.util.Scanner;

public class Question8 {
  public static int mean(int arr[]) {
    int sum = 0;
    int n = arr.length;
    for (int i = 0; i < n; i++) {
      sum += arr[i];
    }
    return sum / n;
  }

  public static double standardDeviation(int arr[]) {
    int n = arr.length;
    int mean = mean(arr);
    double diff = 0;
    double square = 0;
    for (int i = 0; i < n; i++) {
      diff = arr[i] - mean;
      square += diff * diff;
    }
    return (double) Math.sqrt(square / n);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    System.out.println("Mean: " + mean(arr));
    System.out.println("Standard Deviation: " + standardDeviation(arr));
  }
}
