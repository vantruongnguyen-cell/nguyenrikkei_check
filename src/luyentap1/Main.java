package luyentap1;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========= STAFF MANAGEMENT =========");
            System.out.println("1. Add new staff");
            System.out.println("2. Display staff list");
            System.out.println("3. Update staff");
            System.out.println("4. Delete staff");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStaff();
                    break;

                case 2:
                    displayStaff();
                    break;

                case 3:
                    updateStaff();
                    break;

                case 4:
                    deleteStaff();
                    break;

                case 5:
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
    public static void addStaff() {

        System.out.println("\n1. Lecturer");
        System.out.println("2. Admin Staff");
        System.out.print("Choose type: ");

        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter base salary: ");
        double salary = sc.nextDouble();

        if (type == 1) {

            System.out.print("Enter teaching hours: ");
            int hours = sc.nextInt();

            staffList.add(new Lecturer(id, name, salary, hours));

        } else if (type == 2) {

            System.out.print("Enter bonus: ");
            double bonus = sc.nextDouble();

            staffList.add(new  AdminStaff(id, name, salary, bonus));

        } else {
            System.out.println("Invalid type!");
        }
    }

    // Hiển thị danh sách
    public static void displayStaff() {

        if (staffList.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        System.out.println("\n===== STAFF LIST =====");

        // Runtime Polymorphism
        for (Staff s : staffList) {
            s.displayInfo();
            System.out.println("----------------------");
        }
    }

    // Cập nhật
    public static void updateStaff() {

        System.out.print("Enter ID to update: ");
        String id = sc.nextLine();

        for (Staff s : staffList) {

            if (s.getId().equals(id)) {

                System.out.print("Enter new name: ");
                String newName = sc.nextLine();

                System.out.print("Enter new base salary: ");
                double newSalary = sc.nextDouble();

                s.setName(newName);
                s.setBaseSalary(newSalary);

                if (s instanceof Lecturer) {

                    System.out.print("Enter new teaching hours: ");
                    int hours = sc.nextInt();

                    ((Lecturer) s).setTeachingHours(hours);

                } else if (s instanceof AdminStaff) {

                    System.out.print("Enter new bonus: ");
                    double bonus = sc.nextDouble();

                    ((AdminStaff) s).setBonus(bonus);
                }

                System.out.println("Updated successfully!");
                return;
            }
        }

        System.out.println("Staff not found!");
    }

    // Xóa nhân viên
    public static void deleteStaff() {

        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        for (Staff s : staffList) {

            if (s.getId().equals(id)) {
                staffList.remove(s);
                System.out.println("Deleted successfully!");
                return;
            }
        }

        System.out.println("Staff not found!");
    }
}
