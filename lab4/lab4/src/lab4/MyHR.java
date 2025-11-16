//Name: Thomas Guilfoyle
//Course: Software Development Y2
//Module: Object Oriented Software Development
//Lab 4
//Class: MyHr (Driver)
//Purpose: Simple HR system using classes and aggregation

package lab4;

import java.util.Scanner;

public class MyHR {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		// Create 3 offices automatically
		Office[] offices = new Office[3];
		for (int i = 0; i < offices.length; i++) {
			offices[i] = new Office();
		}

		// Array to hold up to 5 employees
		Employee[] employees = new Employee[5];
		int empCount = 0;

		int choice;
		do {
			System.out.println("\n-----MyHR System Menu-----");
			System.out.println("1. List all offices");
			System.out.println("2. Create a new employee record");
			System.out.println("3. List all employees");
			System.out.println("4. Exit");
			System.out.println("Enter choice: ");
			choice = input.nextInt();
			input.nextLine(); // Clear

			switch (choice) {
			case 1:
				System.out.println("\n-----Office List-----");
				for (Office o : offices) {
					System.out.println(o);
					System.out.println("Employees in this office: ");
					System.out.println(o.listEmployees());
				}
				break;

			case 2:
				if (empCount >= 5) {
					System.out.println("Maximum of 5 employees reached!");
					break;
				}

				System.out.println("Emter employee name: ");
				String name = input.nextLine();

				System.out.println("Enter street: ");
				String street = input.nextLine();

				System.out.println("Enter city/town: ");
				String city = input.nextLine();

				System.out.println("Enter County: ");
				String county = input.nextLine();

				Address addr = new Address(street, city, county);

				System.out.println("Enter employee role (eg. Staff, Manager etc.): ");
				String type = input.nextLine();

				String carDetails = "";
				if (type.equalsIgnoreCase("Manager")) {
					System.out.println("Enter company car details: ");
					carDetails = input.nextLine();
				}

				// Choose Office
				System.out.println("\nChoose office number: ");
				for (Office o : offices) {
					System.out.println(o.getRoomNumber() + " (" + o.getNumEmployees() + "/2 occupied)");
				}
				System.out.println("Enter office number: ");
				int officeNum = input.nextInt();
				input.nextLine(); // Clear

				Office selectedOffice = null;
				for (Office o : offices) {
					if (o.getRoomNumber() == officeNum) {
						selectedOffice = o;
						break;
					}
				}

				if (selectedOffice == null) {
					System.out.println("Invalid office number!");
				} else if (selectedOffice.getNumEmployees() >= 2) {
					System.out.println("This office is full!");
				} else {
					Employee e = new Employee(name, type, addr, carDetails, selectedOffice);
					employees[empCount] = e;
					empCount++;
					selectedOffice.addEmployee(e);
					System.out.println("Employee Created successfully!");
				}

				break;

			case 3:
				System.out.println("-----Employee List-----");
				for (int i = 0; i < empCount; i++) {
					System.out.println(employees[i]);
				}
				break;

			case 4:
				System.out.println("Exiting MyHR System...");
				break;

			default:
				System.out.println("Invalid choice!");
			}

		} while (choice != 4);

		input.close();
	}
}