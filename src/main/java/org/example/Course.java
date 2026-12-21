package org.example;
/**
 * @author Caydhen Dumay
 * Course class
 */

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;
    private  static  int nextId = 1;

    /**
     * checks if the sum of weights of all assignment of that course equals 100%
     * @return a boolean value either true or false depending on the weight of assignments equal 100%
     */
    public boolean isAssignmentWeightValid() {
        if (assignments == null || assignments.isEmpty()) {
            return false;
        }

        double totalWeight = 0.0;
        for (Assignment assignment : assignments) {
            if (assignment != null) {
                totalWeight += assignment.weight;
            }
        }

        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    /**
     * adds a student to the student list of the course, also add a new null element to each assignment of this course,
     * and add a new null element for the finalScores
     * @param student is part of the student class
     * @return a boolean value to see if the student can register in the course
     */
    public boolean registerStudent(Student student) {
        if (student == null) {
            return false;
        }

        if (registeredStudents == null) {
            registeredStudents = new ArrayList<>();
        }

        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        if (finalScores == null) {
            finalScores = new ArrayList<>();
        }

        finalScores.add(null);

        if (assignments != null) {
            for (Assignment assignment : assignments) {
                if (assignment != null) {
                    if (assignment.scores == null) {
                        assignment.scores = new ArrayList<>();
                    }

                    assignment.scores.add(null);
                }
            }
        }

        if (student.getRegisteredCourses() == null) {
            student.setRegisteredCourses(new ArrayList<>());
        }

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        return true;
    }

    /**
     * adds a new assignment and it always gives the boolean true
     * @param assignmentName is the field being accessed from the assignment class
     * @param weight is the double value
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        if (assignments == null) {
            assignments = new ArrayList<>();
        }

        Assignment assignment = new Assignment();
        assignment.assignmentName = assignmentName;
        assignment.weight = weight;

        if (assignment.scores == null) {
            assignment.scores = new ArrayList<>();
        }

        if (registeredStudents != null) {
            for (int i = 0; i < registeredStudents.size(); i++) {
                    assignment.scores.add(null);
            }
        }

        assignments.add(assignment);
        return  true;
    }

    /**
     * calculates the weighted average score of a student
      * @return the weighted average
     */
    public int[] calcStudentsAverage() {
        if (registeredStudents == null) {
            return new int[0];
        }

        int[] avg = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0.0;
            if (assignments != null) {
                for (Assignment assignment : assignments) {
                    if (assignment != null && assignment.scores != null && i < assignment.scores.size()) {
                        Integer score = assignment.scores.get(i);
                        if (score != null) {
                            weightedSum += score * (assignment.weight / 100.0);
                        }
                    }
                }
            }

            avg[i] = (int) Math.round(weightedSum);
        }

        return  avg;
    }

    /**
     * generates random scores for each assignment and student, and calculates the final score for each student.
     */
    public void generateScores() {
        if (assignments != null) {
            for (Assignment assignment : assignments) {
                if (assignment != null) {
                    assignment.generateRandomScore();
                }
            }
        }

        int[] gradedAverages = calcStudentsAverage();
        if (finalScores == null) {
            finalScores = new ArrayList<>();
        }
        finalScores.clear();
        for (int avg : gradedAverages) {
            finalScores.add(avg);
        }
    }

    /**
     * displays the scores of a course in a table,
     * with the assignment averages and student weighted average (helper methods might be required)
     */
    public void displayScores() {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId()
                : "D00";
        String idToShow = (courseId != null)
                ? courseId
                : String.format("C-%s-%02d", deptId, nextId);

        System.out.printf("Course: %s (%s)%n", courseName, idToShow);

        System.out.printf("%-22s", "");
        if (assignments != null) {
            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment != null ? assignment.assignmentName : "");
            }
        }
        System.out.printf("%15s%n", "Final Score");

        if (registeredStudents != null) {
            for (int i = 0; i < registeredStudents.size(); i++) {
                Student student = registeredStudents.get(i);
                System.out.printf("%-22s", student != null ? student.getStudentName() : "");

                if (assignments != null) {
                    for (Assignment assignment : assignments) {
                        Integer score = (assignment != null && assignment.scores != null && i < assignment.scores.size())
                                ? assignment.scores.get(i)
                                : null;
                        System.out.printf("%15s", score != null ? score : "-");
                    }
                }

                Integer finalScore = (finalScores != null && i < finalScores.size()) ? finalScores.get(i) : null;
                System.out.printf("%15s%n", finalScore != null ? finalScore : "-");
            }
        }

        System.out.printf("%-22s", "Average");
        if (assignments != null) {
            for (Assignment assignment : assignments) {
                int avg = (assignment != null) ? (int) Math.round(assignment.calcAssignmentAvg()) : 0;
                System.out.printf("%15d", avg);
            }
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        String deptName = (department != null && department.getDepartmentName() != null)
                ? department.getDepartmentName()
                : "";
        return String.format("Course{courseId='%s', courseName='%s', credits=%.1f, departmentName='%s'}",
                courseId, courseName, credits, deptName);
    }

    @Override
    public String toString() {
        String deptName = (department != null && department.getDepartmentName() != null)
                ? department.getDepartmentName()
                : "";

        StringBuilder studentsSb = new StringBuilder("[");
        if (registeredStudents != null) {
            for (int i = 0; i < registeredStudents.size(); i++) {
                Student st = registeredStudents.get(i);
                if (i > 0) {
                    studentsSb.append(", ");
                }
                if (st != null) {
                    String stDept = (st.getDepartment() != null && st.getDepartment().getDepartmentName() != null)
                            ? st.getDepartment().getDepartmentName()
                            : "";
                    studentsSb.append("{studentId='").append(st.getStudentId())
                            .append("', studentName='").append(st.getStudentName())
                            .append("', departmentName='").append(stDept)
                            .append("'}");
                }
            }
        }
        studentsSb.append("]");

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentsSb +
                ", weightValid=" + isAssignmentWeightValid() +
                '}';
    }
}