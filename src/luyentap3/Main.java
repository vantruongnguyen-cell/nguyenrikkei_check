package luyentap3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Drink> menu = new ArrayList<>();

    public static void addDrink() {
        System.out.println("1. Coffee");
        System.out.println("2. FruitTea");
        System.out.print("Chọn: ");
        int choice = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên món: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá: ");
        double price = Double.parseDouble(sc.nextLine());

        if (choice == 1) {
            Coffee cf = new Coffee(id, name, price);
            menu.add(cf);

        } else if (choice == 2) {
            FruitTea ft = new FruitTea(id, name, price);
            menu.add(ft);
        }
    }

    // hiển thị menu
    public static void showMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu rỗng!");
            return;
        }

        for (Drink d : menu) {
            System.out.println(d);
            System.out.print("Cách pha chế: ");
            d.prepare();
            System.out.println("----------------------");
        }
    }

    // áp dụng giảm giá
    public static void applyPromotion() {
        if (menu.isEmpty()) {
            System.out.println("Không có món nào!");
            return;
        }

        System.out.print("Nhập % giảm giá: ");
        double percent = Double.parseDouble(sc.nextLine());

        for (Drink d : menu) {
            d.applyDiscount(percent);
        }

        System.out.println("Đã áp dụng giảm giá!");
    }

    // xóa món
    public static void removeDrink() {
        System.out.print("Nhập ID cần xoá: ");
        String id = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getId().equalsIgnoreCase(id)) {
                menu.remove(i);
                found = true;
                System.out.println("Xoá thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy món!");
        }
    }

    // thống kê
    public static void statistics() {
        if (menu.isEmpty()) {
            System.out.println("Menu rỗng!");
            return;
        }

        double sum = 0;

        for (Drink d : menu) {
            sum += d.getPrice();
        }

        double avg = sum / menu.size();

        System.out.println("Tổng giá trị menu: " + sum);
        System.out.println("Giá trung bình: " + avg);
    }

    // menu chính
    public static void menuProgram() {
        while (true) {
            System.out.println("\n===== COFFEESHOP PRO =====");
            System.out.println("1. Thêm món");
            System.out.println("2. Hiển thị menu");
            System.out.println("3. Áp dụng giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê");
            System.out.println("0. Thoát");

            System.out.print("Chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addDrink();
                    break;

                case 2:
                    showMenu();
                    break;

                case 3:
                    applyPromotion();
                    break;

                case 4:
                    removeDrink();
                    break;

                case 5:
                    statistics();
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void main(String[] args) {
        menuProgram();
    }
}
