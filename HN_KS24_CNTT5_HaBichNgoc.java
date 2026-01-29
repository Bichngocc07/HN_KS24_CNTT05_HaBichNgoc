import java.util.Scanner;

public class HN_KS24_CNTT5_HaBichNgoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] studentList = new String[100];
        int size = 0;
        int choice;
        do {
            System.out.println("\n===== MENU QUẢN LÝ STUDENT ID =====");
            System.out.println("1. Hiển thị danh sách Student ID");
            System.out.println("2. Thêm Student ID (Regex)");
            System.out.println("3. Cập nhật Student ID (CHƯA LÀM)");
            System.out.println("4. Xóa Student ID");
            System.out.println("5. Tìm kiếm Student ID (CHƯA LÀM)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    if (size == 0) {
                        System.out.println("Danh sách Student ID rỗng!");
                    } else {
                        System.out.println("Danh sách Student ID:");
                        for (int i = 0; i < size; i++) {
                            System.out.println((i + 1) + ". " + studentList[i]);
                        }
                    }
                    break;


                case 2:
                    if (size == 100) {
                        System.out.println("Danh sách đã đầy!");
                        break;
                    }

                    String newStudentID;
                    while (true) {
                        System.out.print("Nhập Student ID (Bxxxxxxx): ");
                        newStudentID = sc.nextLine();


                        if (newStudentID.matches("^B\\d{7}$")) {
                            break;
                        } else {
                            System.out.println("Sai định dạng Student ID!");
                        }
                    }

                    studentList[size] = newStudentID;
                    size++;
                    System.out.println("Thêm Student ID thành công!");
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }
}
