package Adapter.EX03;

public class Adapter implements NewStudentInterface{
    private OldStudentDatabase oldStudentDatabase;

    Adapter(OldStudentDatabase oldStudentDatabase){
        this.oldStudentDatabase = oldStudentDatabase;
    }

    @Override
    public String getName() {
        return oldStudentDatabase.getFullName();
    }

    @Override
    public String getEmail() {
        return oldStudentDatabase.getContactNumber();
    }

    @Override
    public double getGPA() {
        return oldStudentDatabase.getPercentageMarks();
    }
}
