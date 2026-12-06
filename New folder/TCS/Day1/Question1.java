//Prime index sum calculation
// input 2 3
// 2 prime number --- 3
// 3 prime number ----5
// sum=3+5=8-1=7
// output 7

import java.util.Scanner;

public class Question1 {
  public static int primeIndexSum(int n) {
    int count = 0;
    int num = 1;
    while (count < n) {
      num++;
      boolean isPrime = true;
      for (int i = 2; i <= Math.sqrt(num); i++) {
        if (num % i == 0) {
          isPrime = false;
          break;
        }
      }
      if (isPrime) {
        count++;
      }
    }
    return num;
  }

  public static int primeSum(int n, int m) {
    int sum = 0;
    sum = primeIndexSum(n) + primeIndexSum(m) - 1;
    return sum;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();

    System.out.println(primeSum(n, m));
  }
}
