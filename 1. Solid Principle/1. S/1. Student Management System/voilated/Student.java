class Student{
  //              Attributes/Fields

        public int id;
        public String name;
        public String email;
        public String course;
        public Double cgpa;

 //               Methods

 public void addStudent(int id, String name){
    System.out.println("Name of new Student is " + name + " and rollno is "+ id);
 }

 public void updateStudent(String name){
    System.out.println("Name of new Student is "+ name);
 }

 public void deleteStudent(int id){
    System.out.println("Student with id" + id + " is Suspended due to improper Behaviour");
 }
//  Get Student By Id
// Get All Students

 public void getStudentByid(int id){
    System.out.println("Student with id "+ id + " is here!!");
 }

 public void allStudent(){
    System.out.println("All Students😎");
 }

}