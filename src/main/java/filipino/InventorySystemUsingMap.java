//package app;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Scanner;
//
//public class InventorySystemUsingMap {
//
//	private Map<String, Item> items;
//	private Scanner scanner;
//
//	public InventorySystemUsingMap() {
//		items = new HashMap<>();
//		scanner = new Scanner(System.in);
//	}
//	
//	private void displayMenu() {
//		System.out.println("\n" +
//				"███╗   ███╗███████╗███╗   ██╗██╗   ██╗\n" +
//				"████╗ ████║██╔════╝████╗  ██║██║   ██║\n" +
//				"██╔████╔██║█████╗  ██╔██╗ ██║██║   ██║\n" +
//				"██║╚██╔╝██║██╔══╝  ██║╚██╗██║██║   ██║\n" +
//				"██║ ╚═╝ ██║███████╗██║ ╚████║╚██████╔╝\n" +
//				"╚═╝     ╚═╝╚══════╝╚═╝  ╚═══╝ ╚═════╝ \n");
//	}
//
//	//method console interface
//	public void run() {
//		
//		StringBuilder s = new StringBuilder();
//		s.append("1. Add Item").append("\n");
//		s.append("2. Sell Item").append("\n");
//		s.append("3. View Inventory").append("\n");
//		s.append("4. Sales Inventory").append("\n");
//		s.append("5. View Unsold").append("\n");
//		s.append("0. Exit").append("\n");
//
//		while(true) {
//			displayMenu();
//			System.out.println(s.toString());
//			System.out.print("Choose an option: ");
//			//validation
//			int choice = scanner.nextInt();
//			scanner.nextLine();
//
//			try {
//				switch(choice) {
//				case 1:
//					addItem();
//					break;
//				case 2:
//					sellItem();
//					break;	
//				case 3:
//					viewInventory();
//					break;
//				case 4:
//					viewSalesReport();
//					break;
//				case 5:
//					viewUnsoldReport();
//					break;
//				case 0:
//					System.out.println("Exiting system. Goodbye!\n");
//					return;
//				default:
//					System.out.println("Invalid option. Please try again.\n");
//				}
//			}catch (Exception e) {
//				e.printStackTrace();
//			}		
//		}
//	}
//
//	//method for adding item
//	public void addItem() {
//		System.out.print("Enter item name: ");
//		String name = scanner.nextLine().toLowerCase();
//
//		System.out.print("Enter quantity: ");
//		int quantity = scanner.nextInt();
//
//		scanner.nextLine();
//
//		if (items.containsKey(name)) {
//			items.get(name).addQuantity(quantity);
//		}
//		else {
//			items.put(name, new Item(name, quantity));	
//		}
//		System.out.println("Item added successfully.\n");
//	}
//
//	//method for selling item
//	public void sellItem() {
//		System.out.print("Enter item name to sell: ");
//		String sellname = scanner.nextLine().toLowerCase();
//		System.out.print("Enter quantity to sell: ");
//		int sellQuantity = scanner.nextInt();
//		scanner.nextLine();
//
//		Item item = items.get(sellname);
//		if (item != null && item.sell(sellQuantity)) {
//			System.out.println("Sale recorded successfully.");
//			if (item.getQuantity() == 0) {
//				items.remove(sellname);
//			}
//		}
//		else {
//			System.out.println("Insufficient stock / Item not found! \n");
//		}
//
//	}
//
//	//method for show inventory
//	public void viewInventory() {
//		if (items.isEmpty()) {
//			System.out.println("Inventory is empty.");
//		}
//		else {
//			System.out.println("Current Inventory:");
//			List<Item> itemList = new ArrayList<Item>(items.values());
//			for (Item item: itemList) {
//				System.out.println(item);
//			}
//		}
//	}
//
//	//method for sales report
//	public void viewSalesReport() {
//		if (items.isEmpty()) {
//			System.out.println("Inventory is empty.");
//		}
//		else {
//			System.out.println("Sale Report: ");
//			List<Item> itemList = new ArrayList<Item>(items.values());
//			for (Item item: itemList) {
//				if (item.getSold() > 0) {
//					System.out.printf("%s: %d sold\n", item.getName(), item.getSold());
//				}
//			}
//		}
//	}
//
//	//method for unsold
//	//method for sales report
//	public void viewUnsoldReport() {
//
//		List<Item> unsoldItems = new ArrayList<>();
//		for (Item item: items.values()) {
//			unsoldItems.add(item);
//		}
//
//		if (unsoldItems.isEmpty()) {
//			System.out.println("All items in inventory have been sold.");
//		}
//		else {
//			System.out.println("Unsold Items Report: ");
//			for (Item item: unsoldItems) {
//				System.out.printf("%s: %d sold\n", item.getName(), item.getQuantity());
//			}
//		}
//	}
//}
package filipino;


