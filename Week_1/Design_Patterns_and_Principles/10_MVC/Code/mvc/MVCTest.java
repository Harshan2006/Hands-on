package mvc;

public class MVCTest {

    public static void main(String[] args) {

        Student model = new Student();

        model.setName("Harshan");

        model.setRollNo("22IT001");

        StudentView view = new StudentView();

        StudentController controller = new StudentController(model, view);

        controller.updateView();

    }

}