package com.dgkdpm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PathCoverageTest {
    
    private final StudentGradeClassifier classifier = new StudentGradeClassifier();

    @Test
    public void testCalculateAverage_PathCoverage() {
        // Path 1: scores is null -> tra ve -1
        assertEquals(-1.0, classifier.calculateAverage(null));
        
        // Path 2: scores rong (length == 0) -> tra ve -1
        assertEquals(-1.0, classifier.calculateAverage(new double[]{}));
        
        // Path 3: scores co 1 phan tu (vong lap chay 1 lan)
        assertEquals(5.0, classifier.calculateAverage(new double[]{5.0}));
        
        // Path 4: scores co nhieu phan tu (vong lap chay nhieu lan)
        assertEquals(7.5, classifier.calculateAverage(new double[]{7.0, 8.0}));
    }

    @Test
    public void testClassifyGrade_PathCoverage() {
        // Voi cau truc if-else if lien tiep khong co vong lap, 
        // Path Coverage tuong duong voi Statement/Branch Coverage.
        // Ta can kiem thu tung nhanh rẽ cua chuong trinh.
        assertEquals("Khong hop le", classifier.classifyGrade(-1.0));
        assertEquals("Yeu", classifier.classifyGrade(2.5));
        assertEquals("Trung binh", classifier.classifyGrade(4.5));
        assertEquals("Kha", classifier.classifyGrade(6.0));
        assertEquals("Gioi", classifier.classifyGrade(7.5));
        assertEquals("Xuat sac", classifier.classifyGrade(9.0));
        assertEquals("Khong hop le", classifier.classifyGrade(12.0));
    }

    @Test
    public void testCountPassedSubjects_PathCoverage() {
        // Path 1: scores is null
        assertEquals(0, classifier.countPassedSubjects(null));
        
        // Path 2: scores is empty
        assertEquals(0, classifier.countPassedSubjects(new double[]{}));
        
        // Path 3: scores co 1 phan tu, if = false
        assertEquals(0, classifier.countPassedSubjects(new double[]{3.0}));
        
        // Path 4: scores co 1 phan tu, if = true
        assertEquals(1, classifier.countPassedSubjects(new double[]{5.0}));
        
        // Path 5: scores co nhieu phan tu, tat ca deu fail (if luon false)
        assertEquals(0, classifier.countPassedSubjects(new double[]{2.0, 3.5}));
        
        // Path 6: scores co nhieu phan tu, tat ca deu pass (if luon true)
        assertEquals(2, classifier.countPassedSubjects(new double[]{4.5, 7.0}));
        
        // Path 7: scores co nhieu phan tu, co fail co pass (if true/false luan phien)
        assertEquals(2, classifier.countPassedSubjects(new double[]{3.0, 5.0, 2.0, 6.0}));
    }

    @Test
    public void testIsEligibleForGraduation_PathCoverage() {
        // Path 1: null -> false
        assertFalse(classifier.isEligibleForGraduation(null));
        
        // Path 2: length = 0 -> false
        assertFalse(classifier.isEligibleForGraduation(new double[]{}));
        
        // Path 3: diem trung binh < 5.0 -> return false ngay lap tuc
        assertFalse(classifier.isEligibleForGraduation(new double[]{4.0, 4.0}));
        
        // Path 4: diem TB >= 5.0 nhung co mon < 3.0 o ngay vi tri dau tien
        assertFalse(classifier.isEligibleForGraduation(new double[]{2.0, 9.0, 8.0}));
        
        // Path 5: diem TB >= 5.0 nhung co mon < 3.0 o cac vi tri tiep theo (khong phai dau tien)
        assertFalse(classifier.isEligibleForGraduation(new double[]{9.0, 8.0, 2.0}));
        
        // Path 6: diem TB >= 5.0 va khong co mon nao < 3.0 -> hoan thanh vong lap, return true
        assertTrue(classifier.isEligibleForGraduation(new double[]{5.0, 5.0, 6.0}));
    }
}
