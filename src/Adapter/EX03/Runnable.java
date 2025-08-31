package Adapter.EX03;

public class Runnable {
    public static void main(String[] args) {
        OldStudentDatabase old = new OldStudentDatabase("0764314505", "Sachindu Kavishka", 3.78);
        NewStudentInterface newStudent = new Adapter(old);

        System.out.println(newStudent.getEmail());
    }
}
