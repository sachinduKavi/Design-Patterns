package Adapter.EX01;

public class Professor implements FacultyMember{
    private String name;
    private String department;

    public Professor(String name, String department) {
        this.name = name;
        this.department = department;
    }

    @Override
    public Double salaryCalculation() {
        System.out.println("Professor salary calculation");
        return 0.0;
    }
}
