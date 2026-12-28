import java.util.*;

public class _12To24 {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int hour = sc.nextInt();
    int min = sc.nextInt();
    int sec = sc.nextInt();
    String period = sc.next();
    System.out.print(hour + ":" + min + ":" + sec + "PM\n");
    if (hour < 1 || hour > 12 ||
        min < 0 || min > 59 ||
        sec < 0 || sec > 59 ||
        (!period.equalsIgnoreCase("AM") &&
            !period.equalsIgnoreCase("PM"))) {
      System.out.println("Invalid Time");
      return;
    }

    if (period.equalsIgnoreCase("PM")) {
      if (hour != 12) {
        hour = hour + 12;
      }
    } else {
      if (hour == 12) {
        hour = 0;
      }
    }

    System.out.print(hour + ":" + min + ":" + sec + "PM");
  }
}
