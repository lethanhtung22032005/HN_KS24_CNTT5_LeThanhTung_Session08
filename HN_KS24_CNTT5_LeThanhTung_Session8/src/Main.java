import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

        public class Main {
            private static List<Student> students = new ArrayList<>();

            public static void main(String[] args) {
                Locale.setDefault(Locale.US);

                Scanner sc = new Scanner(System.in);
                int choice;

                do {
                    System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
                    System.out.println("1. Nhập danh sách sinh viên ");
                    System.out.println("2. Hiển thị danh sách sinh viên ");
                    System.out.println("3. Tìm kiếm sinh viên theo Học lực ");
                    System.out.println("4. Sắp xếp theo học lực giảm dần");
                    System.out.println("5. Thoát ");
                    System.out.println("==================================");
                    System.out.print("Chọn chức năng: ");

                    choice = readInt(sc);

                    switch (choice) {
                        case 1:
                            nhapDanhSach(sc);
                            break;
                        case 2:
                            hienThiDanhSach();
                            break;
                        case 3:
                            break;
                        case 4:
                            break;
                        case 5:
                            System.out.println("Thoát chương trình.");
                            break;
                        default:
                            System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
                    }
                    System.out.println();
                } while (choice != 5);

                sc.close();
            }
            private static int readInt(Scanner sc) {
                int val = 0;
                try {
                    val = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Vui lòng nhập số nguyên hợp lệ.");
                    return readInt(sc);
                }
                return val;
            }
            private static void nhapDanhSach(Scanner sc) {
                System.out.print("Nhập số lượng sinh viên: ");
                int n = readInt(sc);
                for (int i = 0; i < n; i++) {
                    System.out.println("Nhập thông tin sinh viên thứ " + (i + 1) + ":");

                    String id;
                    while (true) {
                        System.out.print("Mã sinh viên (ví dụ SV001): ");
                        id = sc.nextLine().trim();
                        if (validateId(id)) {
                            break;
                        } else {
                            System.out.println("ID không hợp lệ. Yêu cầu bắt đầu bằng 'SV' và có đúng 5 ký tự.");
                        }
                    }

                    System.out.print("Họ và tên: ");
                    String name = sc.nextLine().trim();

                    double score = 0.0;
                    while (true) {
                        System.out.print("Điểm trung bình: ");
                        try {
                            score = Double.parseDouble(sc.nextLine().trim());
                            if (score < 0 || score > 10) {
                                System.out.println("Điểm phải nằm trong [0, 10].");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Vui lòng nhập một số.");
                        }
                    }

                    Student s = new Student(id, name, score);
                    students.add(s);
                }
                System.out.println("Đã nhập xong " + n + " sinh viên.");
            }

            private static boolean validateId(String id) {
                if (id == null) return false;
                if (!id.startsWith("SV")) return false;
                if (id.length() != 5) return false;
                String digits = id.substring(2);
                for (char c : digits.toCharArray()) {
                    if (!Character.isDigit(c)) return false;
                }
                return true;
            }
            private static void hienThiDanhSach() {
                if (students.isEmpty()) {
                    System.out.println("Danh sách trống.");
                    return;
                }
                System.out.println("Danh sách sinh viên:");
                for (Student s : students) {
                    System.out.println(s.toString());
                }
            }

        }