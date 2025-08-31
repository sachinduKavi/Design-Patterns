package Adapter.EX01;

public class Runnable {
    public static void main(String[] args) {
//        Professor professor = new Professor("Sajan", "CSI");
        FacultyMember person = FacultyMemberFactory.getFacultyMember("lecturer", "Laya", "CSI");
        person.salaryCalculation();
    }
}
