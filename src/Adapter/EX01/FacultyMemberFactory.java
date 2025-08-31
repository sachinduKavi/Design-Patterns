package Adapter.EX01;

public class FacultyMemberFactory {

    public static FacultyMember getFacultyMember(String type, String name, String department)  {


        return switch (type.toUpperCase()) {
            case "LECTURER" -> new Lecture(name, department);
            case "PROFESSOR" -> new Professor(name, department);
            default -> null;
        };
    }

}
