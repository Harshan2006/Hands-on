package mvc;

public class MVCTest {

    public static void main(String[] args) {

        Student student = new Student("Harshan", 101, "A");

        StudentView view = new StudentView();

        StudentController controller =
                new StudentController(student, view);

        controller.updateView();

        controller.setStudentName("Rahul");
        controller.setStudentGrade("A+");

        controller.updateView();

    }

}