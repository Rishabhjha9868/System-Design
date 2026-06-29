public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Rishabh", 21);

        Student s2 = new Student(s1);

        s1.display();
        s2.display();

    }

}