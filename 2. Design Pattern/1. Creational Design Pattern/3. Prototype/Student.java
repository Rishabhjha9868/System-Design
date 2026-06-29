public class Student {

    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student(Student student) {
        this.name = student.name;
        this.age = student.age;
    }

    public void display() {
        System.out.println(name +   + age);
    }
}