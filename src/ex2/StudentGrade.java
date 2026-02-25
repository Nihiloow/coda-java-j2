package ex2;

public class StudentGrade implements Comparable<StudentGrade>{

    public int grade;
    public String name;

    public StudentGrade(int grade, String name) {
        this.grade = grade;
        this.name = name;
    }

    public int compareTo(StudentGrade grade) {
        return this.grade - grade.grade;
    }
}
