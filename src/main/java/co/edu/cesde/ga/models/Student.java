package co.edu.cesde.ga.models;

public class Student extends Persons {

    private Long studentId;
    private String birthDate;

    public Student(Long studentId) {
        this.studentId = studentId;
    }

    public Student(){
        super();
        this.studentId = null;
        this.birthDate = null;
    }

    public Student(Long userID, String code, String documentNumber, String firstName, String lastName, Boolean status, String birthDate) {
        super(userID, code, documentNumber, firstName, lastName, status);
        this.birthDate = birthDate;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Student" + super.toString() +
        "birthDate= '" + birthDate + '\'' ;
    }
}
