package org.learningjava.oop;

public class Student extends Person {
    public String schoolName;
    public String[] grades;

    public Student(String name, int age, String occupation, String schoolName, String[] grades) {
        super(name, age, occupation);

        this.schoolName = schoolName;
        this.grades = grades;
    }

    @Override
    public void showInfo() {
        super.showPersonInfo();

        System.out.print("\n=-=-=- Student Info -=-=-=");
        System.out.printf("\nschoolName: %s", this.schoolName);

        StringBuilder sb = new StringBuilder();

        for (String grade : this.grades) {
            sb.append(grade).append(", ");
        }
        sb.setLength(sb.length() - 2);

        System.out.printf("\nGrades: %s", sb.toString());   
    }
}