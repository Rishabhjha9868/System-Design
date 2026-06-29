public class main {
    public static void main(String[] args) {
        addStudent addStudent = new addStudent();
        addStudent.addNewStudent("Rohan");
        updateStudent updateStudent = new updateStudent();
        updateStudent.updateNewStudent("Rohan");

        DeleteStudent deleteStudent = new DeleteStudent();
        deleteStudent.deleteStudent(18);

        GetStudentById getStudentById = new GetStudentById();
        getStudentById.getStudentByid(10);

        AllStudent allStudent = new AllStudent();
        allStudent.allStudent();
    }
}
