package co.edu.cesde.ga.models;

public class Teacher extends Persons {
    private Long teacherId;
    public Teacher() {
        super();
    }

    public Teacher(Long userID, String code, String documentNumber, String firstName, String lastName, Boolean status) {
        super(userID, code, documentNumber, firstName, lastName, status);
        this.teacherId = null;
    }

    @Override
    public String toString() {
        return "Teacher = " + super.toString();
    }
}
