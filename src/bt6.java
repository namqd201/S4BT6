import java.util.Scanner;

public class bt6 {
    static Scanner sc = new Scanner(System.in);
    static double[] salaries = new double[1000];
    static int n = 0;
    static boolean daSapXepTang = false;
    public static void main(String[] args) {
        while (true) {
            menu();
            System.out.print("Chọn chức năng: ");
            int chon = sc.nextInt();

            switch (chon) {
                case 1:
                    nhapLuong();
                    break;
                case 2:
                    hienThiLuong();
                    break;
                case 3:
                    sapXepLuong();
                    break;
                case 4:
                    timKiemLuong();
                    break;
                case 5:
                    thongKeLuong();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình!");
                    System.exit(0);
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    static void menu() {
        System.out.println("\n========= MENU =========");
        System.out.println("1. Nhập lương nhân viên");
        System.out.println("2. Xem danh sách lương");
        System.out.println("3. Sắp xếp lương");
        System.out.println("4. Tìm kiếm lương");
        System.out.println("5. Thống kê lương");
        System.out.println("0. Thoát");
        System.out.println("========================");
    }

    static void nhapLuong() {
        System.out.print("Nhập số lượng nhân viên: ");
        n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Số lượng nhân viên không hợp lệ!");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập lương nhân viên thứ " + (i + 1) + ": ");
            salaries[i] = sc.nextDouble();
        }

        daSapXepTang = false;
        System.out.println("Đã nhập xong dữ liệu!");
    }

    static void hienThiLuong() {
        if (n == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.println("Danh sách lương:");
        for (int i = 0; i < n; i++) {
            System.out.println("Nhân viên " + (i + 1) + ": " + salaries[i]);
        }
    }

    static void sapXepLuong() {
        if (n == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.println("1. Tăng dần");
        System.out.println("2. Giảm dần");
        System.out.print("Chọn: ");
        int chon = sc.nextInt();

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (chon == 1 && salaries[i] > salaries[j]) {
                    double temp = salaries[i];
                    salaries[i] = salaries[j];
                    salaries[j] = temp;
                }
                if (chon == 2 && salaries[i] < salaries[j]) {
                    double temp = salaries[i];
                    salaries[i] = salaries[j];
                    salaries[j] = temp;
                }
            }
        }

        daSapXepTang = (chon == 1);
        System.out.println("Đã sắp xếp xong!");
        hienThiLuong();
    }

    static void timKiemLuong() {
        if (n == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.print("Nhập mức lương cần tìm: ");
        double x = sc.nextDouble();

        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search (chỉ dùng khi đã sắp xếp tăng dần)");
        System.out.print("Chọn: ");
        int chon = sc.nextInt();

        if (chon == 1) {
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (salaries[i] == x) {
                    System.out.println("Tìm thấy tại vị trí: " + i);
                    found = true;
                }
            }
            if (!found)
                System.out.println("Không tìm thấy!");
        }

        else if (chon == 2) {
            if (!daSapXepTang) {
                System.out.println("Chưa sắp xếp tăng dần, không dùng được Binary Search!");
                return;
            }

            int left = 0, right = n - 1;
            boolean found = false;

            while (left <= right) {
                int mid = (left + right) / 2;
                if (salaries[mid] == x) {
                    System.out.println("✅ Tìm thấy tại vị trí: " + mid);
                    found = true;
                    break;
                } else if (salaries[mid] < x) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            if (!found)
                System.out.println("Không tìm thấy!");
        }
    }

    static void thongKeLuong() {
        if (n == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        double tong = 0;
        double max = salaries[0];
        double min = salaries[0];

        for (int i = 0; i < n; i++) {
            tong += salaries[i];
            if (salaries[i] > max) max = salaries[i];
            if (salaries[i] < min) min = salaries[i];
        }

        double tb = tong / n;
        int demTrenTB = 0;

        for (int i = 0; i < n; i++) {
            if (salaries[i] > tb) demTrenTB++;
        }

        System.out.println("Tổng lương: " + tong);
        System.out.println("Lương trung bình: " + tb);
        System.out.println("Lương cao nhất: " + max);
        System.out.println("Lương thấp nhất: " + min);
        System.out.println("Số nhân viên có lương trên trung bình: " + demTrenTB);
    }
}
