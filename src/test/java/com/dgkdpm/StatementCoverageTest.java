package com.dgkdpm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatementCoverageTest {
    
    private final StudentGradeClassifier classifier = new StudentGradeClassifier();

    @Test
    public void testCalculateAverage() {
        assertEquals(-1.0, classifier.calculateAverage(null));
        assertEquals(-1.0, classifier.calculateAverage(new double[]{}));
        assertEquals(7.5, classifier.calculateAverage(new double[]{7.0, 8.0}));
    }

    @Test
    public void testClassifyGrade() {
        assertEquals("Khong hop le", classifier.classifyGrade(-1.0));
        assertEquals("Yeu", classifier.classifyGrade(3.5));
        assertEquals("Trung binh", classifier.classifyGrade(5.0));
        assertEquals("Kha", classifier.classifyGrade(6.5));
        assertEquals("Gioi", classifier.classifyGrade(8.0));
        assertEquals("Xuat sac", classifier.classifyGrade(9.5));
        assertEquals("Khong hop le", classifier.classifyGrade(11.0));
    }

    @Test
    public void testCountPassedSubjects() {
        assertEquals(0, classifier.countPassedSubjects(null));
        assertEquals(0, classifier.countPassedSubjects(new double[]{}));
        assertEquals(2, classifier.countPassedSubjects(new double[]{3.0, 4.0, 5.0}));
    }

    @Test
    public void testIsEligibleForGraduation() {
        assertFalse(classifier.isEligibleForGraduation(null));
        assertFalse(classifier.isEligibleForGraduation(new double[]{}));
        assertFalse(classifier.isEligibleForGraduation(new double[]{4.0, 4.0}));
        assertFalse(classifier.isEligibleForGraduation(new double[]{9.0, 2.0}));
        assertTrue(classifier.isEligibleForGraduation(new double[]{6.0, 7.0}));
    }
}
