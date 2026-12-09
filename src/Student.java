import javax.naming.Name;

public class Student {
    private String name;
    private int studentld;
    private int grade;

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentld() {
        return studentld;
    }

    public void setStudentld(int studentld) {
        this.studentld = studentld;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public Student(String name, int studentld, int grade) {
        this.name = name;
        this.studentld = studentld;
        this.grade = grade;
    }

    public Student() {
    }

    public void displayInfo(){
        System.out.println("Name :" + name);
        System.out.println("ID :" + studentld);
        System.out.println("Grade :" + grade);
    }
    public void updateGrade( int newGrade){
        this.grade = newGrade;
    }
    public String isPassed(){
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else if (grade >= 50) return "E";
        else return "F";

    }

    public String getName() {
        return name;
    }

    public String getGradeLetter() {
        return null;
    }
}