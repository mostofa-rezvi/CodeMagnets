import java.util.Calendar;

public class Main {
  public static void main(String[] args) {
    MenuItem[] menuItems = new MenuItem[6];

    menuItems[0] = new MenuItem("Index 0 (Even)", "Served Tue/Thu/Sat", false, 2.99);
    menuItems[1] = new MenuItem("Index 1 (Odd)", "Served Mon/Wed/Fri/Sun", false, 2.99);
    menuItems[2] = new MenuItem("Index 2 (Even)", "Served Tue/Thu/Sat", true, 3.49);
    menuItems[3] = new MenuItem("Index 3 (Odd)", "Served Mon/Wed/Fri/Sun", true, 3.49);
    menuItems[4] = new MenuItem("Index 4 (Even)", "Served Tue/Thu/Sat", false, 5.00);
    menuItems[5] = new MenuItem("Index 5 (Odd)", "Served Mon/Wed/Fri/Sun", true, 1.99);

    System.out.println("=== HEAD FIRST DESIGN PATTERNS: ITERATOR CODE MAGNETS ===");

    Calendar rightNow = Calendar.getInstance();
    System.out.println("Today is Day of Week ID: " + rightNow.get(Calendar.DAY_OF_WEEK));
    System.out.println("(Sunday=1, Monday=2, Tuesday=3, etc...)");
    System.out.println(":::::::::::");

    AlternatingDinerMenuIterator iterator = new AlternatingDinerMenuIterator(menuItems);

    System.out.println("Lunch Menu for today:");

    while (iterator.hasNext()) {
      MenuItem item = iterator.next();
      System.out.println(item.getName() + " -- " + item.description);
    }
  }
}