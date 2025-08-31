package Adapter.EX01;

public class Lecture implements FacultyMember{
    private String name;
    private String department;

    public Lecture(String name, String department) {
        this.name = name;
        this.department = department;
    }

    @Override
    public Double salaryCalculation() {
        System.out.println("Lecture salary calculation");
        return 0.0;
    }
}
