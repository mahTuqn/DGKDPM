package com.dgkdpm;

/**
 * Chương trình phân loại điểm sinh viên.
 * 
 * Chương trình nhận vào danh sách điểm của sinh viên,
 * tính điểm trung bình và phân loại học lực.
 * 
 * Có sử dụng vòng lặp (for) và lệnh rẽ nhánh (if-else).
 */
public class StudentGradeClassifier {

    /**
     * Tính điểm trung bình từ mảng điểm.
     * Sử dụng vòng lặp for để duyệt qua các điểm.
     *
     * @param scores mảng điểm số
     * @return điểm trung bình, hoặc -1 nếu mảng rỗng/null
     */
    public double calculateAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }

        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }

        return sum / scores.length;
    }

    /**
     * Phân loại học lực dựa trên điểm trung bình.
     * Sử dụng lệnh rẽ nhánh if-else.
     *
     * @param averageScore điểm trung bình
     * @return chuỗi phân loại học lực
     */
    public String classifyGrade(double averageScore) {
        if (averageScore < 0) {
            return "Khong hop le";
        } else if (averageScore < 4.0) {
            return "Yeu";
        } else if (averageScore < 5.5) {
            return "Trung binh";
        } else if (averageScore < 7.0) {
            return "Kha";
        } else if (averageScore < 8.5) {
            return "Gioi";
        } else if (averageScore <= 10.0) {
            return "Xuat sac";
        } else {
            return "Khong hop le";
        }
    }

    /**
     * Đếm số môn đạt (điểm >= 4.0).
     * Sử dụng vòng lặp for và lệnh rẽ nhánh if.
     *
     * @param scores mảng điểm số
     * @return số môn đạt, hoặc 0 nếu mảng rỗng/null
     */
    public int countPassedSubjects(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 4.0) {
                count++;
            }
        }

        return count;
    }

    /**
     * Kiểm tra sinh viên có đủ điều kiện tốt nghiệp không.
     * Điều kiện: điểm trung bình >= 5.0 VÀ không có môn nào dưới 3.0.
     *
     * @param scores mảng điểm số
     * @return true nếu đủ điều kiện, false nếu không
     */
    public boolean isEligibleForGraduation(double[] scores) {
        if (scores == null || scores.length == 0) {
            return false;
        }

        double average = calculateAverage(scores);
        if (average < 5.0) {
            return false;
        }

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 3.0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Phương thức main để chạy chương trình.
     */
    public static void main(String[] args) {
        StudentGradeClassifier classifier = new StudentGradeClassifier();

        double[] scores = {7.5, 8.0, 6.5, 9.0, 5.5};

        System.out.println("=== CHUONG TRINH PHAN LOAI DIEM SINH VIEN ===");
        System.out.println("Danh sach diem: ");
        for (double score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();

        double average = classifier.calculateAverage(scores);
        System.out.println("Diem trung binh: " + average);

        String grade = classifier.classifyGrade(average);
        System.out.println("Xep loai hoc luc: " + grade);

        int passed = classifier.countPassedSubjects(scores);
        System.out.println("So mon dat: " + passed + "/" + scores.length);

        boolean eligible = classifier.isEligibleForGraduation(scores);
        System.out.println("Du dieu kien tot nghiep: " + (eligible ? "Co" : "Khong"));
    }
}
