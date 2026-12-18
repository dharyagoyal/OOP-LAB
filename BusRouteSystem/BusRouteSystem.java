import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteSystem {
    public static void main(String[] args) {

        System.out.println("Name : Dharya Goyal\nUSN : 1BM25CS112\n");
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        // Pre-populating initial route stops
        route.add("Majestic");
        route.add("Basavanagudi");
        route.add("Jayanagar");

        System.out.println("--- Bus Route Management System ---");
        System.out.println("1. Add Stop at Beginning");
        System.out.println("2. Add Stop at End");
        System.out.println("3. Add Stop at Specific Position");
        System.out.println("4. Remove Stop by Name");
        System.out.println("5. Remove Stop by Position");
        System.out.println("6. Search for a Bus Stop");
        System.out.println("7. Display Complete Route");
        System.out.println("8. Exit");

        while (true) {
            System.out.print("\nEnter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    String firstStop = sc.nextLine();
                    route.addFirst(firstStop);
                    System.out.println("Added '" + firstStop + "' at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    String lastStop = sc.nextLine();
                    route.addLast(lastStop);
                    System.out.println("Added '" + lastStop + "' at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int addPos = sc.nextInt();
                    sc.nextLine();
                    if (addPos >= 0 && addPos <= route.size()) {
                        System.out.print("Enter stop name: ");
                        String midStop = sc.nextLine();
                        route.add(addPos, midStop);
                        System.out.println("Added '" + midStop + "' at position " + addPos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String remName = sc.nextLine();
                    if (route.remove(remName)) {
                        System.out.println("Removed '" + remName + "' from the route.");
                    } else {
                        System.out.println("Bus stop '" + remName + "' not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int remPos = sc.nextInt();
                    sc.nextLine();
                    if (remPos >= 0 && remPos < route.size()) {
                        String removed = route.remove(remPos);
                        System.out.println("Removed '" + removed + "' from position " + remPos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + searchStop + "' found at position " + index + ".");
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The route has no bus stops.");
                    } else {
                        System.out.println("Current Bus Route: " + String.join(" -> ", route));
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
