import java.util.*;

public class Main {

    static ArrayList<String> dsBienSo = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n******************QUẢN LÝ BIỂN SỐ XE****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    themBienSo();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    timKiem();
                    break;
                case 4:
                    timTheoMaTinh();
                    break;
                case 5:
                    sapXep();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // Thêm biển số xe
    public static void themBienSo() {
        System.out.print("Nhập số lượng biển số cần thêm: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập biển số xe thứ " + (i + 1) + ": ");
            String bienSo = sc.nextLine();
            dsBienSo.add(bienSo);
        }
    }

    // Hiển thị danh sách
    public static void hienThi() {
        if (dsBienSo.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.println("Danh sách biển số xe:");
        for (String bs : dsBienSo) {
            System.out.println(bs);
        }
    }

    // Tìm kiếm chính xác biển số
    public static void timKiem() {
        System.out.print("Nhập biển số cần tìm: ");
        String tim = sc.nextLine();

        if (dsBienSo.contains(tim)) {
            System.out.println("Tìm thấy biển số: " + tim);
        } else {
            System.out.println("Không tìm thấy biển số.");
        }
    }

    // Tìm theo mã tỉnh
    public static void timTheoMaTinh() {
        System.out.print("Nhập mã tỉnh (VD: 30, 51...): ");
        String maTinh = sc.nextLine();

        boolean found = false;

        for (String bs : dsBienSo) {
            if (bs.startsWith(maTinh)) {
                System.out.println(bs);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có biển số thuộc tỉnh này.");
        }
    }

    // Sắp xếp tăng dần
    public static void sapXep() {
        Collections.sort(dsBienSo);
        System.out.println("Đã sắp xếp biển số xe tăng dần.");
    }
}