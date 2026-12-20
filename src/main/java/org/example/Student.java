package org.example;
/**
 * @author Caydhen Dumay
 * Student class
 */

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department, ArrayList<Course> registeredCourses) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * registers a course, this method (1) adds the course to the student's `registeredCourses` list,
     * (2) adds the `student` to the course's `registeredStudents` list,
     * (3) appends a `null` for the `scores` of each assignment of the course. If the course is already registered (exists in the student's `registeredCourses` list),
     * directly returns `false` without adding anything.
     * @param course is part of the course class
     * @return a boolean value which depends on if the student can register in the course
     */
    public boolean registerCourse(Course course) {
        if (course == null) {
            return false;
        }

        if (registeredCourses == null) {
            registeredCourses = new ArrayList<>();
        }

        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);

        if (course.getRegisteredStudents() == null) {
            course.setRegisteredStudents(new ArrayList<>());
        }

        if (!course.getRegisteredStudents().contains(this)) {
            course.getRegisteredStudents().add(this);
        }

        if (course.getFinalScores() == null) {
            course.setFinalScores(new ArrayList<>());
        }

        course.getFinalScores().add(null);

        if (course.getAssignments() != null) {
            for (Assignment assignment : course.getAssignments()) {
                if (assignment != null) {
                    if (assignment.scores == null) {
                        assignment.scores = new ArrayList<>();
                    }

                    assignment.scores.add(null);
                }
            }
        }

        return true;
    }

    /**
     * drops a course, remove the course from the student's `registeredCourses` list,
     * and remove the student from the course's `registeredStudents` list. If the course is not registered yet (not in the student's `registeredCourses` list),
     * directly returns `false` without removing anything.
     * @param course is part the courses in the course class
     * @return a boolean value which depends on if the student can drop the course
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        return true;
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + deptName + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        ArrayList<String> courseSummaries = new ArrayList<>();

        if (registeredCourses != null) {
            for (Course course : registeredCourses) {
                if (course != null) {
                    String courseDeptName = (course.getDepartment() != null) ? course.getDepartment().getDepartmentName() : "error";
                    courseSummaries.add(String.format("[%s: %s (%s)", course.getCourseId(), course.getCourseName(), courseDeptName));
                }
            }
        }

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", departmentName='" + deptName + '\'' +
                ", registeredCourses='" + courseSummaries + '\'' +
                '}';
    }
}