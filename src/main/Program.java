package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.employee;
import entities.outsourcedEmployee;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<employee> list = new ArrayList<>();
		
		System.out.print("Enter the number of employees: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println("Employee #" + i + " data: ");
			System.out.print("Outsourced (y/n)? ");
			String outsourced = sc.next();
			char firstLetter = outsourced.charAt(0);
			sc.nextLine();
			
			if (firstLetter == 'n') {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Hours: ");
				Integer hours = sc.nextInt();
				System.out.print("Value per hour: ");
				Double valuePerHour = sc.nextDouble();
				employee emp = new employee(name, hours, valuePerHour);
				list.add(emp);
			} else if (firstLetter == 'y') {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Hours: ");
				Integer hours = sc.nextInt();
				System.out.print("Value per hour: ");
				Double valuePerHour = sc.nextDouble();
				System.out.print("Additional charge: ");
				Double additionalCharge = sc.nextDouble();
				outsourcedEmployee outEmp = new outsourcedEmployee(name, hours, valuePerHour, additionalCharge);
				list.add(outEmp);
			}
		}
		
		System.out.println();
		System.out.println("PAYMENTS: ");
		for (employee emp : list) {
			System.out.println(emp.getName() + " - $ " + emp.payment());
		}
		
		sc.close();
	}

}
