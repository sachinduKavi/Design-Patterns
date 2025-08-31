package Adapter.EX03;

class NewStudent implements NewStudentInterface {
    private String name;
    private String email;
    private double gpa;

    public NewStudent(String name, String email, double gpa) {
        this.name = name;
        this.email = email;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getGPA() { return gpa; }
}
