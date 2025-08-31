package Adapter.EX03;

public class OldStudentDatabase {
    private String fullName;
    private String contactNumber;
    private double percentageMarks;

    public OldStudentDatabase(String contactNumber, String fullName, double percentageMarks) {
        this.contactNumber = contactNumber;
        this.fullName = fullName;
        this.percentageMarks = percentageMarks;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public double getPercentageMarks() {
        return percentageMarks;
    }
}
