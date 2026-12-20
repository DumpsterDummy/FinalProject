This programming project focuses on demonstrating how each classed is connected to each other.

The creation of the address class stores the information of the street, street number, the city, the province and the postal code.
It has a method to check if the postal is valid by using the format "CDCDCD".
C means character and D means digit. Also, the provinces include the territories of Canada since their part of the country.
This classed is used to store the information of the students address.

The department class stores the information of the department's identification, name and will update that id by increasing it by one.
Like the Address class, it has a method to check if the department's name is valid or not.
This class is used to store the information of the student's department and the course's department.

Student class stores the student's information such as their name, address, department, gender and their id.
Furthermore, it also shows the list of courses the student is registered in.
The student is able to register in a course of their choosing by using the method to register course and may also be able to drop a course aswell.
The course class uses the Student class to keep track of the registered students.

The Assignment class stores the weight, name, id and the list of scores of each assignment.
It has a method to calculate the average of a specific assignment which can be tested by the method of generating random scores.
This class is used by the Course class the list of assignments.

The Course class stores the information of the name, id, credits, department, list of assignments, list of registered students in the course itself.
It has several methods to check if the assignment's weigh is valid and if the assignment can be added to the course.
Moreover, is has a method of registering a student to the course which let's the other method calculate the student's weighted average to determine their score.
You may test the calculation by generating scores and display them to see each individual calculation which corresponds to the student,
the number of assignments, the course and the final score.

The Util class is a small class that a method putting any string to title case. This used by the fields of student name, course name 
and department name to make the code less messy.

Name: Caydhen Dumay
ID: 2675387
Date: 20 December 2026
Git repository: https://github.com/DumpsterDummy/FinalProject.git
