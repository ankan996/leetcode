package BasicDSA.Java8_1;

import java.util.List;

public class Student {
    private int id;
    private String name;
    private int age;
    private double marks;
    private List<String> subjects;

    public Student() {}

    public Student(int id, String name, int age, double marks, List<String> subjects) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.subjects = subjects;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", marks=" + marks +
                ", subjects=" + subjects +
                '}';
    }
}