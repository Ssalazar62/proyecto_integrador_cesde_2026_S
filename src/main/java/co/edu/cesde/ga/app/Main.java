package co.edu.cesde.ga.app;

import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;

import java.sql.SQLOutput;

public class Main {
    // Se bloquean las líneas porque vamos a usar el código para las clases abstractas

    /*public static void main (String [] args) {
        System.out.println("Hellow World!");
        Persons persons = new Persons();
        Persons persons2 = new Persons();
        Persons persons1 = new Persons();
        Persons persons3 = new Persons();

        persons.setFirstName("Juan");
        persons.getFirstName();
        persons2.setFirstName("Luisa");
        persons2.getFirstName();
        persons3.setFirstName("Carlota");
        persons3.getFirstName();

        Persons persons4 = new Persons(1L, "33", "1017230507", "Santiago", "Salazar", true);

        System.out.println(persons.toString());
        System.out.println(persons1.toString());
        System.out.println(persons2.toString());
        System.out.println(persons3.toString());
        System.out.println(persons4.toString());

        Student student = new Student();
        student.setFirstName("Jaime");
        student.setBirthDate("1995-06-02");
        System.out.println(student.toString());

        Teacher teacher = new Teacher();
        teacher.setFirstName("Jacobo");
        System.out.println(teacher.toString());

        Student student1 = new Student(2L, "32", "1036657406", "Luisa", "Rodriguez", true, "2000-02-01");
        System.out.println(student1.toString());

        Teacher teacher1 = new Teacher(3L, "01", "70751812", "Jhon", "Salazar", true);
        System.out.println(teacher1.toString());
        }*/

    // El siguiente código es para crear datos con las clases marcadas como abstractas.
     public static void main(String[] args) {
        System.out.println("Hello World!");

        Persons person1 = new Student();
        person1.setFirstName("Santiago");

        System.out.println(person1);

        Student student1 = new Student(2L, "32", "1036657406", "Luisa", "Rodriguez", true, "2000-02-01");
        System.out.println(student1);

        Teacher teacher1 = new Teacher(3L, "01", "70751812", "Jhon", "Salazar", true);
        System.out.println(teacher1);
    }
    }



