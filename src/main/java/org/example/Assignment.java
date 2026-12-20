package org.example;
/**
 * @author Caydhen Dumay
 * Assignment class
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Assignment {
    private String assignmentId;
    public String assignmentName;
    public double weight;
    public List<Integer> scores;
    private static int nextId = 1;
    private static Random random = new Random();

    /**
     * calculates the average score for the assignment
     * @return the average scores of the assignments
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }

        int sum  = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score !=  null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return (double) sum / count;
    }

    /**
     * generates random scores for all students in an assignment using a ranking system from [0, 10] which will give a score from [0 ,100]
     */
    public void generateRandomScore() {
        if (scores == null) {
            scores = new ArrayList<>();
        }

        for (int i = 0; i < scores.size(); i++) {
            int classification = random.nextInt(11);

            int score = switch (classification) {
                case 0 -> random.nextInt(60);
                case 1, 2 -> 60 + random.nextInt(10);
                case 3, 4 -> 70 + random.nextInt(10);
                case 5, 6, 7, 8 -> 80 + random.nextInt(10);
                default -> 90 + random.nextInt(11);
            };

            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append('}');
        return sb.toString();
    }
}