//Name: Thomas Guilfoyle
//Course: Software Development Y2
//Module: Object Oriented Software Development
//Lab 4
//Class: Office
//Purpose: Simple HR system using classes and aggregation

package lab4;

public class Office {
	private static int nextRoomNumber = 100;
	private int roomNumber;
	private Employee[] assignedEmployees;
	private int numEmployees;

	public Office() {
		this.roomNumber = nextRoomNumber++;
		assignedEmployees = new Employee[2];
		numEmployees = 0;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public int getNumEmployees() {
		return numEmployees;
	}

	public void addEmployee(Employee e) {
		if (numEmployees < 2) {
			assignedEmployees[numEmployees] = e;
			numEmployees++;
		}
	}

	public String listEmployees() {
		if (numEmployees == 0) {
			return "No employees assigned. \n";
		}

		String list = "";
		for (int i = 0; i < numEmployees; i++) {
			list += assignedEmployees[i].toString() + "\n";
		}
		return list;
	}

	public String toString() {
		return "Office Room: " + roomNumber + "\nNumber of Employees: " + numEmployees + "\n--------------------\n";
	}
}
