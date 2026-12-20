package org.example;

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
    private  static  int nextId;

    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null) ? department.getDepartmentId() : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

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
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            if (assignment != null && assignment.scores != null) {
                assignment.scores.add(null);
            }
        }

        finalScores.add(null);
        return true;
    }

    /**
     * adds a new assignment and it always gives the boolean true
     * @param assignmentName is the field being accessed from the assignment class
     * @param weight is the double value
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment();
        assignment.weight = weight;
        assignment.assignmentName = assignmentName;
        for (int i = 0; i < registeredStudents.size(); i++) {
            if (assignment.scores != null) {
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
        int[] avg = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0.0;
            for (Assignment assignment : assignments) {
                if (assignment != null && assignment.scores != null && i < assignment.scores.size()) {
                    Integer score = assignment.scores.get(i);
                    if (score != null) {
                        weightedSum += score * (assignment.weight / 100);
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
        for (Assignment assignment : assignments) {
            if (assignment != null) {
                assignment.generateRandomScore();
            }
        }

        int[] gradedAverages = calcStudentsAverage();
        finalScores.clear();
        for (int avg : gradedAverages) {
            finalScores.add(avg);
        }
    }
}