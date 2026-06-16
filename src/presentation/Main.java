package presentation;

import business.SubjectManager;
import model.Subject;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();

        // Du lieu mau ban dau de kiem thu
        manager.addSubject(new Subject("MH01", "Lap trinh Java", 4, "15/06/2026"));
        manager.addSubject(new Subject("MH02", "Co so du lieu", 3, "20/06/2026"));
        manager.addSubject(new Subject("MH03", "Cau truc du lieu", 4, "01/07/2026"));

        while (true) {
            System.out.println("\n===== QUAN LY MON HOC =====");
            System.out.println("1. Hien thi danh sach mon hoc");
            System.out.println("2. Them mon hoc moi");
            System.out.println("3. Xoa mon hoc theo code");
            System.out.println("4. Tim kiem mon hoc theo ten");
            System.out.println("5. Loc mon hoc theo tin chi (> 3)");
            System.out.println("6. Thoat");
            System.out.print("Chon chuc nang: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap ki tu so tu 1 den 6!");
                continue;
            }

            if (choice == 6) {
                System.out.println("Tam biet!");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println("--- DANH SACH MON HOC ---");
                    manager.displaySubjects();
                    break;

                case 2:
                    System.out.println("--- THEM MON HOC MOI ---");
                    System.out.print("Nhap ma mon hoc (code): ");
                    String code = scanner.nextLine().trim();
                    if (manager.isCodeExist(code)) {
                        System.out.println("Loi: Ma mon hoc nay da ton tai!");
                        break;
                    }

                    System.out.print("Nhap ten mon hoc (name): ");
                    String name = scanner.nextLine().trim();

                    int credits = 0;
                    while (true) {
                        try {
                            System.out.print("Nhap so tin chi (credits): ");
                            credits = Integer.parseInt(scanner.nextLine());

                            // Kiem tra dieu kien ngoai le nghiep vu
                            if (credits < 0 || credits > 10) {
                                throw new IllegalArgumentException("Loi: So tin chi phai tu 0 den 10! Vui long nhap lai.");
                            }
                            break; // Neu hop le thi thoat vong lap nhap credits
                        } catch (NumberFormatException e) {
                            System.out.println("Loi dinh dang: Tin chi phai la ky tu so! Vui long nhap lai.");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage()); // In thong bao loi am hoac > 10
                        }
                    }

                    System.out.print("Nhap ngay bat dau (startDate - dd/MM/yyyy): ");
                    String startDate = scanner.nextLine().trim();

                    // Them vao danh sach
                    manager.addSubject(new Subject(code, name, credits, startDate));
                    System.out.println("Them mon hoc thanh cong.");
                    break;

                case 3:
                    System.out.print("Nhap ma mon hoc can xoa: ");
                    String codeDel = scanner.nextLine().trim();
                    if (manager.removeSubject(codeDel)) {
                        System.out.println("Xoa mon hoc thanh cong.");
                    } else {
                        System.out.println("Loi: Khong tim thay mon hoc co ma " + codeDel);
                    }
                    break;

                case 4:
                    System.out.print("Nhap ten mon hoc can tim: ");
                    String searchName = scanner.nextLine().trim();
                    System.out.println("--- KET QUA TIM KIEM ---");
                    manager.searchByName(searchName);
                    break;

                case 5:
                    System.out.println("--- KET QUA LOC ---");
                    manager.filterByCredits();
                    break;

                default:
                    System.out.println("Loi: Lua chon khong hop le (1 -> 6).");
            }
        }
        scanner.close();
    }
}