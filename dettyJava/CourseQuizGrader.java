import java.util.Scanner;

public class CourseQuizGrader {

public static double getAverage (int [] setOfGrades) {

int total = 0;

for (int grade : setOfGrades) {

total += grade;

}

return (double) total / setOfGrades.length;
}

public double [] getQuizAverage(int [][] grades) {

int numberOfQuiz = grades[0].length;

double [] average = new double [numberOfQuiz];

for (int quiz = 0; quiz < numberOfQuiz; quiz++) {

int total = 0;

for (int [] setOfGrades : grades) {

total += setOfGrades[quiz];

}

average [quiz] = (double) total / grades.length;

}

return average;

}

public static void outputGrades (int [][] grades) {

System.out.print("Student");
for (int quiz = 0; quiz < grades[0].length; quiz++) {

System.out.printf("QZ %d ", quiz + 1);

}

System.out.println("AVG");


}

public static void main (String[] args) {

Scanner sc = new Scanner (System.in);

System.out.print("Enter number of Students: ");
int numberOfStudents = sc.nextInt();

System.out.print("Enter number of Quizzes: ");
int numberOfQuizzes = sc.nextInt();

int [][] grades = new int [numberOfStudents][numberOfQuizzes];

for (int count = 0; count < numberOfStudents; count++) {

for (int index = 0; index < numberOfQuizzes; index++) {

System.out.printf("Score for quiz %d: ", index + 1);
grades [count][index] = sc.nextInt();

}

System.out.println(getAverage (grades [count]));

}

}

}