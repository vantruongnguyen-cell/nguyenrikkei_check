package luyentap2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Asset> list = new ArrayList<>();

    public static void showValue(Asset a) {
        System.out.println("Tai san: " + a.getName());
        System.out.println("Gia tri hien tai: " + a.getMarketValue());
    }

    // nhập tài sản
    public static void addAsset() {
        System.out.println("1. Computer");
        System.out.println("2. NetworkDevice");
        System.out.print("Chon: ");
        int choice = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ma tai san: ");
        String code = sc.nextLine();

        System.out.print("Nhap ten tai san: ");
        String name = sc.nextLine();

        System.out.print("Nhap gia mua: ");
        double price = Double.parseDouble(sc.nextLine());

        if (choice == 1) {
            System.out.print("Nhap RAM: ");
            int ram = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap CPU: ");
            String cpu = sc.nextLine();

            Computer c = new Computer(code, name, price, ram, cpu);
            list.add(c);

        } else if (choice == 2) {
            System.out.print("Nhap so cong: ");
            int ports = Integer.parseInt(sc.nextLine());

            NetworkDevice n = new NetworkDevice(code, name, price, ports);
            list.add(n);
        }
    }

    // xuất báo cáo
    public static void report() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (Asset a : list) {
            System.out.println(a);
            showValue(a);
            System.out.println("----------------------");
        }
    }

    // overloading tìm theo mã
    public static void search(String assetCode) {
        boolean found = false;

        for (Asset a : list) {
            if (a.getAssetCode().equalsIgnoreCase(assetCode)) {
                System.out.println(a);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay!");
        }
    }

    // overloading tìm theo giá
    public static void search(double purchasePrice) {
        boolean found = false;

        for (Asset a : list) {
            if (a.getPurchasePrice() > purchasePrice) {
                System.out.println(a);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong co tai san nao!");
        }
    }

    // sửa giá mua
    public static void updatePrice() {
        System.out.print("Nhap ma tai san can sua: ");
        String code = sc.nextLine();

        boolean found = false;

        for (Asset a : list) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                System.out.print("Nhap gia moi: ");
                double newPrice = Double.parseDouble(sc.nextLine());

                a.setPurchasePrice(newPrice);

                System.out.println("Cap nhat thanh cong!");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay tai san!");
        }
    }

    public static void menu() {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap tai san");
            System.out.println("2. Xuat bao cao");
            System.out.println("3. Tim theo ma");
            System.out.println("4. Tim theo gia");
            System.out.println("5. Sua gia mua");
            System.out.println("0. Thoat");

            System.out.print("Chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addAsset();
                    break;

                case 2:
                    report();
                    break;

                case 3:
                    System.out.print("Nhap ma can tim: ");
                    String code = sc.nextLine();
                    search(code);
                    break;

                case 4:
                    System.out.print("Nhap muc gia: ");
                    double price = Double.parseDouble(sc.nextLine());
                    search(price);
                    break;

                case 5:
                    updatePrice();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh!");
                    return;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    public static void main(String[] args) {
        menu();
    }
}
