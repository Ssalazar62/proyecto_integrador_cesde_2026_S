package co.edu.cesde.ga.app;

import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.models.Enrollment;
import co.edu.cesde.ga.models.Grade;
import co.edu.cesde.ga.models.Group;
import co.edu.cesde.ga.models.GroupSubject;
import co.edu.cesde.ga.models.Period;
import co.edu.cesde.ga.models.Program;
import co.edu.cesde.ga.models.Role;
import co.edu.cesde.ga.models.Subject;
import co.edu.cesde.ga.models.User;
import co.edu.cesde.ga.models.UserRole;


import java.sql.SQLOutput;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class Main {
    public static void main (String [] args) {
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


        Program program = new Program(1L, "PRG-01", "Tecnología en Sistemas");
        System.out.println(program);


        Subject subject = new Subject(4L, "LOG-101", "Lógica Programación", 3, program.getProgramId());
        System.out.println(subject.getName());


        Period period = new Period(20261L, "2026-1", LocalDate.of(2026, 1, 15), LocalDate.of(2026, 6, 30));
        System.out.println(period);


        Group group = new Group(5L, "G1A", program.getProgramId(), period.getPeriodId(), "Sábados");
        System.out.println(group.getCode());


        GroupSubject gs = new GroupSubject(6L, group.getGroupId(), subject.getSubjectId(), 500L);
        System.out.println(gs);


        Enrollment enrollment = new Enrollment(7L, 1L, group.getGroupId(), "ACTIVE", LocalDateTime.now());
        System.out.println(enrollment.getStatus());


        Grade grade = new Grade(8L, gs.getGroupSubjectId(), 1L, 4.5, "Aprobado");
        System.out.println(grade);


        User user = new User(9L, "Rogelia", "Rogeliastar@cesde.net", "Cesde123", "Activo", LocalDateTime.now());
        Role role = new Role(10L, "ADMIN", "Administrador");
        UserRole userRole = new UserRole(user.getUserId(), role.getRoleId());

        System.out.println(user);
        System.out.println(role);
        System.out.println(userRole);

    }
    }

