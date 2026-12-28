import java.util.Scanner;

public class SumRowCol {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    // int col=sc.nextInt();
    int sum = 0;
    int arr[][] = new int[n][n];
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        arr[i][j] = sc.nextInt();
      }
    }
    int rowSum = 0;
    int colSum = 0;
    for (int i = 0; i < n; i++) {
      rowSum = 0;
      for (int j = 0; j < n; j++) {
        rowSum = rowSum + arr[i][j];
      }
      System.out.print(rowSum + " ");
    }
    for (int i = 0; i < n; i++) {
      colSum = 0;
      for (int j = 0; j < n; j++) {
        colSum = colSum + arr[j][i];
      }
      System.out.print(colSum + " ");
    }

  }
}
