# Đảm bảo Kiểm định Phần mềm (ĐGKĐPM)

## Chương trình: Phân loại điểm sinh viên (StudentGradeClassifier)

### Mô tả
Chương trình nhận vào danh sách điểm của sinh viên, thực hiện:
- **Tính điểm trung bình** (sử dụng vòng lặp `for`)
- **Phân loại học lực** (sử dụng lệnh rẽ nhánh `if-else`): Yếu, Trung bình, Khá, Giỏi, Xuất sắc
- **Đếm số môn đạt** (sử dụng vòng lặp `for` + rẽ nhánh `if`)
- **Kiểm tra điều kiện tốt nghiệp** (kết hợp vòng lặp và rẽ nhánh)

### Cấu trúc dự án
```
DGKDPM/
├── pom.xml
├── src/
│   ├── main/java/com/dgkdpm/
│   │   └── StudentGradeClassifier.java
│   └── test/java/com/dgkdpm/
│       ├── StatementCoverageTest.java    (Bao phủ lệnh)
│       └── PathCoverageTest.java         (Bao phủ đường đi)
└── README.md
```

### Yêu cầu
- Java 8+
- Maven 3.6+

### Chạy chương trình
```bash
mvn compile exec:java -Dexec.mainClass="com.dgkdpm.StudentGradeClassifier"
```

### Chạy kiểm thử
```bash
mvn test
```
