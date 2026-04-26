package co.edu.cesde.ga.models;

public class Teacher extends Persons {
    public Teacher() {
        super();
    }

    public Teacher(Long userID, String code, String documentNumber, String firstName, String lastName, Boolean status) {
        super(userID, code, documentNumber, firstName, lastName, status);
    }

    @Override
    public String toString() {
        return "Teacher = " + super.toString();
    }

    public Object getTeacherId() {
        return null;
    }

    public void setTeacherId(Long aLong) {
    }
}
