package luyentap2;

import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private ArrayList<T> subjectList;

    public SubjectManager() {
        this.subjectList = new ArrayList<>();
    }

    public void addSubject(T subject) {
        subjectList.add(subject);
        System.out.println("-> Thêm môn học thành công!");
    }

    public void displaySubjects() {
        if (subjectList.isEmpty()) {
            System.out.println("Danh sách môn học đang trống.");
            return;
        }
        System.out.println("--- DANH SÁCH MÔN HỌC ---");
        for (T subject : subjectList) {
            System.out.println(subject.toString());
        }
    }

    public void removeSubject(String code) {
        boolean isFound = false;
        for (int i = 0; i < subjectList.size(); i++) {
            if (subjectList.get(i).getCode().equals(code)) {
                subjectList.remove(i);
                isFound = true;
                System.out.println("-> Đã xóa môn học có mã: " + code);
                break;
            }
        }

        if (!isFound) {
            System.out.println("-> Lỗi: Không tìm thấy môn học có mã " + code);
        }
    }

    public void searchByName(String name) {
        boolean isFound = false;
        for (T subject : subjectList) {
            if (subject.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(subject.toString());
                isFound = true;
            }
        }

        if (!isFound) {
            System.out.println("Không có môn học phù hợp");
        }
    }

    public void filterByCredits() {
        boolean isFound = false;
        System.out.println("--- CÁC MÔN CÓ TÍN CHỈ > 3 ---");
        for (T subject : subjectList) {
            if (subject.getCredits() > 3) {
                System.out.println(subject.toString());
                isFound = true;
            }
        }

        if (!isFound) {
            System.out.println("-> Không có môn học nào có số tín chỉ > 3.");
        }
    }
}
