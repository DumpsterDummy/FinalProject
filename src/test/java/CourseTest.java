import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class CourseTest {
    @Test
    void isAssignmentWeightValid_SumIs100() {
        Course course = new Course();
        course.addAssignment("Assignment 01", 40.0);
        course.addAssignment("Exam 01", 60.0);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentWeightValid_SumIsNot100() {
        Course course = new Course();
        course.addAssignment("Assignment 01", 35.0);
        course.addAssignment("Exam 01", 21.5);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentWeightValid_WithNUll() {
        Course course = new Course();
        course.addAssignment(null, 0.0);
        course.addAssignment(null, 0.0);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentWeightValid_SumIs100WithIntegers() {
        Course course = new Course();
        course.addAssignment("Assignment 01", 25);
        course.addAssignment("Exam 01", 75);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void calcStudentsAverage_WeightedScores_ReturnsRoundedAverages() {
        Department dept = new Department("Physics");
        Course course = new Course();

        course.addAssignment("Homework", 40.0);
        course.addAssignment("Exam", 60.0);

        Student s1 = new Student("Jonan", Student.Gender.MALE, new Address(176, "Balzac", "Bangkok", Address.Province.MB, "V5R2W9"), dept, new ArrayList<>());
        Student s2 = new Student("Basil", Student.Gender.MALE, new Address(16, "Bwrik", "Singapore", Address.Province.SK, "K5M2T9"), dept, new ArrayList<>());

        course.registerStudent(s1);
        course.registerStudent(s2);

        course.getAssignments().get(0).scores.set(0, 80);
        course.getAssignments().get(1).scores.set(0, 90);

        course.getAssignments().get(0).scores.set(1, 70);
        course.getAssignments().get(1).scores.set(1, 75);

        int[] averages = course.calcStudentsAverage();

        Assertions.assertEquals(2, averages.length);
        Assertions.assertEquals(86, averages[0]);
        Assertions.assertEquals(73, averages[1]);
    }

    @Test
    void calcStudentsAverage_NoStudents_ReturnsEmptyArray() {
        Course course = new Course();
        course.addAssignment("Homework", 100.0);

        int[] averages = course.calcStudentsAverage();

        Assertions.assertEquals(0, averages.length);
    }

    @Test
    void calcStudentsAverage_NullScores_TreatsNullAsZero() {
        Department dept = new Department("Computer Science");
        Course course = new Course();

        course.addAssignment("Homework", 40.0);
        course.addAssignment("Exam", 60.0);

        Student s1 = new Student("alice smith", Student.Gender.FEMALE, new Address(90, "Queens", "Berlin", Address.Province.QC, "H7J8K9"), dept, new ArrayList<>());
        Student s2 = new Student("bob lee", Student.Gender.MALE, new Address(78, "Kings", "Gilgamesh", Address.Province.BC, "Y2B5U3"), dept, new ArrayList<>());

        course.registerStudent(s1);
        course.registerStudent(s2);

        course.getAssignments().get(0).scores.set(0, 80);
        course.getAssignments().get(1).scores.set(0, 90);

        course.getAssignments().get(0).scores.set(1, 70);
        course.getAssignments().get(1).scores.set(1, 75);

        int[] averages = course.calcStudentsAverage();

        Assertions.assertEquals(2, averages.length);
        Assertions.assertEquals(86, averages[0]);
        Assertions.assertEquals(73, averages[1]);
    }

    @Test
    void calcStudentsAverage_HalfDecimal_RoundsUpToNearestInt() {
        Department dept = new Department("Physics");
        Course course = new Course();

        course.addAssignment("Lab", 50.0);
        course.addAssignment("Exam", 50.0);

        Student student = new Student("samira khan", Student.Gender.FEMALE, new Address(12, "Maple", "Laval", Address.Province.QC, "H7A1B2"), dept, new ArrayList<>()
        );

        course.registerStudent(student);

        course.getAssignments().get(0).scores.set(0, 85);
        course.getAssignments().get(1).scores.set(0, 86);

        int[] averages = course.calcStudentsAverage();

        Assertions.assertEquals(1, averages.length);
        Assertions.assertEquals(86, averages[0]);
    }

    @Test
    void addAssignment_RepeatedName_AddsSecondEntryWhenAllowed() {
        Course course = new Course();

        Assertions.assertTrue(course.addAssignment("Lab", 15.0));
        Assertions.assertTrue(course.addAssignment("Lab", 15.0));

        Assertions.assertEquals(2, course.getAssignments().size());
        Assertions.assertEquals("Lab", course.getAssignments().get(0).assignmentName);
        Assertions.assertEquals("Lab", course.getAssignments().get(1).assignmentName);
    }

    @Test
    void addAssignment_SingleAssignmentNoStudents_AddsAssignmentWithEmptyScores() {
        Course course = new Course();

        boolean added = course.addAssignment("Lab 1", 25.0);

        Assertions.assertTrue(added);
        Assertions.assertNotNull(course.getAssignments());
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("Lab 1", course.getAssignments().get(0).assignmentName);
        Assertions.assertEquals(25.0, course.getAssignments().get(0).weight);
        Assertions.assertNotNull(course.getAssignments().get(0).scores);
        Assertions.assertEquals(0, course.getAssignments().get(0).scores.size());
    }

    @Test
    void addAssignment_MultipleAssignments_PreservesOrderAndCount() {
        Course course = new Course();

        Assertions.assertTrue(course.addAssignment("Quiz 1", 20.0));
        Assertions.assertTrue(course.addAssignment("Midterm", 30.0));
        Assertions.assertTrue(course.addAssignment("Final Exam", 50.0));

        Assertions.assertEquals(3, course.getAssignments().size());
        Assertions.assertEquals("Quiz 1", course.getAssignments().get(0).assignmentName);
        Assertions.assertEquals("Midterm", course.getAssignments().get(1).assignmentName);
        Assertions.assertEquals("Final Exam", course.getAssignments().get(2).assignmentName);
    }

    @Test
    void addAssignment_NullAssignmentsList_InitializesAndAddsAssignment() {
        Course course = new Course();

        boolean added = course.addAssignment("Lab 2", 20.0);

        Assertions.assertTrue(added);
        Assertions.assertNotNull(course.getAssignments());
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("Lab 2", course.getAssignments().get(0).assignmentName);
        Assertions.assertEquals(20.0, course.getAssignments().get(0).weight);
    }

    @Test
    void registerStudent_NullStudent_ReturnsFalse() {
        Course course = new Course();

        Assertions.assertFalse(course.registerStudent(null));
    }

    @Test
    void registerStudent_ValidStudent_ReturnsTrue() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(90, "Queens", "Berlin", Address.Province.QC, "H7J8K9");
        Student s1 = new Student("alice smith", Student.Gender.FEMALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        Assertions.assertTrue(course.registerStudent(s1));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void registerStudent_DuplicateStudent_ReturnsFalse() {
        Department dept = new Department("Mathematics");
        Address addr = new Address(78, "Kings", "Gilgamesh", Address.Province.BC, "Y2B5U3");
        Student s1 = new Student("bob lee", Student.Gender.MALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        Assertions.assertTrue(course.registerStudent(s1));
        Assertions.assertFalse(course.registerStudent(s1));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void registerStudent_WithAssignments_AddsNullScores() {
        Department dept = new Department("Physics");
        Address addr = new Address(12, "Maple", "Laval", Address.Province.QC, "H7A1B2");
        Student s1 = new Student("maya patel", Student.Gender.FEMALE, addr, dept, new ArrayList<>());

        Course course = new Course();
        course.addAssignment("Quiz 1", 50.0);
        course.addAssignment("Final", 50.0);

        Assertions.assertTrue(course.registerStudent(s1));
        Assertions.assertNull(course.getAssignments().get(0).scores.get(0));
        Assertions.assertNull(course.getAssignments().get(1).scores.get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }
}