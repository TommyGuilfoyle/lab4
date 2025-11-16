// Name: Thomas Guilfoyle
// Course: Software Development Y2
// Module: Object Oriented Software Development
// Lab 4
// Class: Address
// Purpose: Simple HR system using classes and aggregation

package lab4;

public class Address {
	private String street;
	private String city;
	private String county;

	public Address(String street, String city, String county) {
		this.street = street;
		this.city = city;
		this.county = county;
	}

	public String toString() {
		return street + ", " + city + ", " + county + ".";
	}
}