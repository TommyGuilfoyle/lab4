//Name: Thomas Guilfoyle
//Course: Software Development Y2
//Module: Object Oriented Software Development
//Lab 4
//Class: Employee
//Purpose: Simple HR system using classes and aggregation

package lab4;

public class Employee {
	private static int nextEmpNum = 1000;
	private int empNum;
	private String name;
	private String type;
	private Address address;
	private String carDetails;
	private Office office;

	public Employee(String name, String type, Address address, String carDetails, Office office) {
		this.empNum = nextEmpNum++;
		this.name = name;
		this.type = type;
		this.address = address;
		this.carDetails = carDetails;
		this.office = office;
	}

	public static int getNumberOfEmployees() {
		return nextEmpNum - 1000;
	}

	public String getType() {
		return type;
	}

	public String toString() {
		String result = "Employee Number: " + empNum + "\nName: " + name + "\nType: " + type + "\nAddress: " + address
				+ "\nOffice: " + office.getRoomNumber();
		if (type.equalsIgnoreCase("Manager")) {
			result += "\nCar Details: " + carDetails;
		}

		result += "\n--------------------\n";

		return result;

	}
}