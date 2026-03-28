package co.edu.cesde.ga.models;

public class Student extends Persons {

    private Long studentId;
    private String birthDate;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Student(Long studentId) {
        this.studentId = studentId;
    }

    public Student(){
        super();
        this.studentId = null;
        this.birthDate = null;
    }

    public Student(Long studentId, String code, String documentNumber, String firstName, String lastName, Boolean status, String birthDate) {
        // Pasamos los datos a la clase padre (Persons)
        super(studentId, code, documentNumber, firstName, lastName, status);
        // Asignamos el ID también a la clase hija si es necesario,
        // o simplemente usamos el del padre.
        this.studentId = studentId;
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
