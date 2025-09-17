//Gilay
package port;
import java.util.*;
public class Port_Management {
	private static Deque<container> containerStack = new ArrayDeque<>();
	private static Deque<ship> shipQueue = new ArrayDeque<>();
	private static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		int choice;
		do {		
			System.out.println("\n=== Port Container Management System ===");
			System.out.println("[1] Store container (push)");
			System.out.println("[2] View port containers");
			System.out.println("[3] Register arriving ship (enqueue)");
			System.out.println("[4] View waiting ships");
			System.out.println("[5] Load next ship (pop container + poll ship)");
        	System.out.println("[0] Exit");
        	System.out.print("Enter choice: ");
        	choice = Integer.parseInt(sc.nextLine());
  
        	switch (choice) {
            case 1 :
            	 storeContainer();
            	 break;
            case 2 : 
            	viewContainers();
            	break;
            case 3 : 
            	registerShip();
            	break;
            case 4 : 
            	viewShips();
            	break;
            case 5 : 
            	loadNextShip();
            	break;
            case 0 :
            	System.out.println("System is Exiting! BABUSH!");
            	break;
            default: 
            	System.out.println("Invalid choice! Try again.");
            	break;
        }
		}while (choice != 0);	
	}
	
	private static void storeContainer() {
        System.out.print("Enter Container ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();
        System.out.print("Enter Weight (ex: 500kg): ");
        String weight = sc.nextLine();

        container c = new container(id, desc, weight);
        containerStack.push(c);
        System.out.println("Stored: " + c);
    }
	
	private static void viewContainers() {
        if (containerStack.isEmpty()) {
            System.out.println("No containers at the port.");
            return;
        }
        System.out.println("\nTOP →");
        for (container c : containerStack) {
            System.out.println(c);
        }
        System.out.println("← BOTTOM");
    }
	
	private static void registerShip() {
        System.out.print("Enter Ship Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Captain Name: ");
        String captain = sc.nextLine();

        ship s = new ship(name, captain);
        shipQueue.add(s);
        System.out.println("Registered: " + s);
    }
	private static void viewShips() {
        if (shipQueue.isEmpty()) {
            System.out.println("No ships waiting.");
            return;
        }
        System.out.println("\nFRONT →");
        for (ship s : shipQueue) {
            System.out.println(s);
        }
        System.out.println("← REAR");
    }
	private static void loadNextShip() {
        if (containerStack.isEmpty()) {
            System.out.println("No containers available to load.");
            return;
        }
        if (shipQueue.isEmpty()) {
            System.out.println("No ships waiting.");
            return;
        }

        container c = containerStack.pop();
        ship s = shipQueue.poll();
        System.out.println("Loaded: " + c + " → " + s);
        System.out.println("Remaining containers: " + containerStack.size());
        System.out.println("Remaining ships waiting: " + shipQueue.size());
    }
}
