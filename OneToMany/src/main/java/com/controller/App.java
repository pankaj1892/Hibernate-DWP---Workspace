package com.controller;

import com.dao.InstructorDAO;
import com.dao.InstructorDAOImpl;
import com.entity.Instructor;
import com.entity.InstructorDetail;
import com.entity.Course;
import java.util.List;
import java.util.Scanner;

public class App {
	private static final InstructorDAO instructorDAO = new InstructorDAOImpl();
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			System.out.println("\n===== CRUD MENU =====");
			System.out.println("1. Add Instructor");
			System.out.println("2. View Instructor");
			System.out.println("3. Update Instructor");
			System.out.println("4. Delete Instructor");
			System.out.println("5. Add Course");
			System.out.println("6. View Courses");
			System.out.println("7. Exit");
			System.out.print("Enter your choice: ");

			int choice = scanner.nextInt();
			scanner.nextLine(); 

			switch (choice) {
			case 1:
				addInstructor();
			case 2:
				viewInstructor();
			case 3:
				updateInstructor();
			case 4:
				deleteInstructor();

			case 5: {
				System.out.println("Exiting program...");
				System.exit(0);
			}
			default:
				System.out.println("Invalid choice! Try again.");
			}
		}
	}

	private static void addInstructor() {
		System.out.print("Enter first name: ");
		String firstName = scanner.nextLine();
		System.out.print("Enter last name: ");
		String lastName = scanner.nextLine();
		System.out.print("Enter email: ");
		String email = scanner.nextLine();
		System.out.print("Enter YouTube channel: ");
		String channel = scanner.nextLine();
		System.out.print("Enter hobby: ");
		String hobby = scanner.nextLine();

		Instructor instructor = new Instructor(firstName, lastName, email);
		InstructorDetail instructorDetail = new InstructorDetail(channel, hobby);
		instructor.setInstructorDetail(instructorDetail);

		instructorDAO.save(instructor);
		System.out.println("Instructor added successfully!");
	}

	private static void viewInstructor() {
		System.out.print("Enter instructor ID: ");
		int id = scanner.nextInt();
		Instructor instructor = instructorDAO.findById(id);
		if (instructor != null) {
			System.out.println("Instructor Details:");
			System.out.println("Name: " + instructor.getFirstName() + " " + instructor.getLastName());
			System.out.println("Email: " + instructor.getEmail());
			System.out.println("Channel: " + instructor.getInstructorDetail().getChannel());
			System.out.println("Hobby: " + instructor.getInstructorDetail().getHobby());
		} else {
			System.out.println("Instructor not found!");
		}
	}

	private static void updateInstructor() {
		System.out.print("Enter instructor ID: ");
		int id = scanner.nextInt();
		scanner.nextLine(); // consume newline

		Instructor instructor = instructorDAO.findById(id);
		if (instructor != null) {
			System.out.print("Enter new first name (leave blank to keep current): ");
			String firstName = scanner.nextLine();
			if (!firstName.isBlank())
				instructor.setFirstName(firstName);

			System.out.print("Enter new last name (leave blank to keep current): ");
			String lastName = scanner.nextLine();
			if (!lastName.isBlank())
				instructor.setLastName(lastName);

			System.out.print("Enter new email (leave blank to keep current): ");
			String email = scanner.nextLine();
			if (!email.isBlank())
				instructor.setEmail(email);

			instructorDAO.update(instructor);
			System.out.println("Instructor updated successfully!");
		} else {
			System.out.println("Instructor not found!");
		}
	}

	private static void deleteInstructor() {
		System.out.print("Enter instructor ID to delete: ");
		int id = scanner.nextInt();
		instructorDAO.delete(id);
		System.out.println("Instructor deleted successfully!");
	}

}
