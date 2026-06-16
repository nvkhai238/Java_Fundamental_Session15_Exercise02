package business;

import model.Subject;
import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private final ArrayList<T> subjectList;

    public SubjectManager() {
        this.subjectList = new ArrayList<>();
    }

    // 1. Hien thi danh sach mon hoc
    public void displaySubjects() {
        if (subjectList.isEmpty()) {
            System.out.println("Danh sach mon hoc dang trong.");
            return;
        }
        for (T sub : subjectList) {
            System.out.println(sub);
        }
    }

    // 2. Them mon hoc
    public void addSubject(T subject) {
        subjectList.add(subject);
    }

    // 3. Xoa mon hoc theo code
    public boolean removeSubject(String code) {
        for (int i = 0; i < subjectList.size(); i++) {
            if (subjectList.get(i).getCode().equalsIgnoreCase(code)) {
                subjectList.remove(i);
                return true; // Xoa thanh cong
            }
        }
        return false; // Khong tim thay code de xoa
    }

    // 4. Tim kiem mon hoc theo ten
    public void searchByName(String name) {
        boolean found = false;
        for (T sub : subjectList) {
            if (sub.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(sub);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co mon hoc phu hop");
        }
    }

    // 5. Loc mon hoc theo tin chi (> 3)
    public void filterByCredits() {
        boolean found = false;
        System.out.println("Cac mon hoc co so tin chi > 3:");
        for (T sub : subjectList) {
            if (sub.getCredits() > 3) {
                System.out.println(sub);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co mon hoc nao co tin chi > 3");
        }
    }

    // Ham bo tro: Kiem tra trung ma code
    public boolean isCodeExist(String code) {
        for (T sub : subjectList) {
            if (sub.getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }
}