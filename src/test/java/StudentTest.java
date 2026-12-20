import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class StudentTest {
    @Test
    void newStudent_StartsWithEmptyRegisteredCourses() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(90, "Queens", "Berlin", Address.Province.QC, "H7J8K9");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept, new ArrayList<>());

        Assertions.assertNotNull(student.getRegisteredCourses());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    void registerStudent_AddsCourseToStudentRegisteredCourses() {
        Department dept = new Department("Mathematics");
        Address addr = new Address(78, "Kings", "Gilgamesh", Address.Province.BC, "Y2B5U3");
        Student student = new Student("bob lee", Student.Gender.MALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        Assertions.assertTrue(course.registerStudent(student));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertEquals(course, student.getRegisteredCourses().get(0));
    }

    @Test
    void registerStudent_DuplicateCourse_DoesNotAddTwice() {
        Department dept = new Department("Physics");
        Address addr = new Address(12, "Maple", "Laval", Address.Province.QC, "H7A1B2");
        Student student = new Student("maya patel", Student.Gender.FEMALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        Assertions.assertTrue(course.registerStudent(student));
        Assertions.assertFalse(course.registerStudent(student));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void registerCourse_ValidCourse_AddsCourseAndSyncsStudent() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(90, "Queens", "Berlin", Address.Province.QC, "H7J8K9");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        boolean added = student.registerCourse(course);

        Assertions.assertTrue(added);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
    }

    @Test
    void dropCourse_RegisteredCourse_RemovesCourseAndReturnsTrue() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(90, "Queens", "Berlin", Address.Province.QC, "H7J8K9");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        student.registerCourse(course);

        Assertions.assertTrue(student.dropCourse(course));
        Assertions.assertFalse(student.getRegisteredCourses().contains(course));
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    void dropCourse_UnregisteredCourse_ReturnsFalse() {
        Department dept = new Department("Mathematics");
        Address addr = new Address(78, "Kings", "Gilgamesh", Address.Province.BC, "Y2B5U3");
        Student student = new Student("bob lee", Student.Gender.MALE, addr, dept, new ArrayList<>());
        Course course = new Course();

        Assertions.assertFalse(student.dropCourse(course));
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    void dropCourse_NullCourse_ReturnsFalse() {
        Department dept = new Department("Physics");
        Address addr = new Address(12, "Maple", "Laval", Address.Province.QC, "H7A1B2");
        Student student = new Student("maya patel", Student.Gender.FEMALE, addr, dept, new ArrayList<>());

        Assertions.assertFalse(student.dropCourse(null));
    }

    @Test
    void dropCourse_OneOfMultipleCourses_KeepsRemainingCourse() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(45, "Oak", "Laval", Address.Province.QC, "H7N3C4");
        Student student = new Student("liam chen", Student.Gender.MALE, addr, dept, new ArrayList<>());

        Course course1 = new Course();
        Course course2 = new Course();
        student.registerCourse(course1);
        student.registerCourse(course2);

        Assertions.assertTrue(student.dropCourse(course1));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertTrue(student.getRegisteredCourses().contains(course2));
        Assertions.assertFalse(student.getRegisteredCourses().contains(course1));
    }
}