/* package co.edu.cesde.ga.app;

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
*/

// SE COMENTA EL CODIGO ANTERIOR, POR SI SE NECESITA MAS ADELANTE

package co.edu.cesde.ga.app;

import co.edu.cesde.ga.models.*;
import co.edu.cesde.ga.repository.*;
import co.edu.cesde.ga.repository.impl.*;
import co.edu.cesde.ga.service.*;
import co.edu.cesde.ga.service.impl.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== INICIO PROYECTO INTEGRADOR CESDE =====");

        //Se crean los repositorios

        ProgramRepository programRepository = new ProgramRepositoryInMemory();
        SubjectRepository subjectRepository = new SubjectRepositoryInMemory();
        PeriodRepository periodRepository = new PeriodRepositoryInMemory();
        GroupRepository groupRepository = new GroupRepositoryInMemory();
        GroupSubjectRepository groupSubjectRepository = new GroupSubjectRepositoryInMemory();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepositoryInMemory();
        GradeRepository gradeRepository = new GradeRepositoryInMemory();
        UserRepository userRepository = new UserRepositoryInMemory();
        RoleRepository roleRepository = new RoleRepositoryInMemory();
        UserRoleRepository userRoleRepository = new UserRoleRepositoryInMemory();

        /* Creación de Services */

        ProgramService programService = new ProgramServiceImpl(programRepository);
        SubjectService subjectService = new SubjectServiceImpl(subjectRepository);
        PeriodService periodService = new PeriodServiceImpl(periodRepository);
        GroupService groupService = new GroupServiceImpl(groupRepository);
        GroupSubjectService groupSubjectService = new GroupSubjectServiceImpl(groupSubjectRepository);
        EnrollmentService enrollmentService = new EnrollmentServiceImpl(enrollmentRepository);
        GradeService gradeService = new GradeServiceImpl(gradeRepository);
        UserService userService = new UserServiceImpl(userRepository);
        RoleService roleService = new RoleServiceImpl(roleRepository);
        UserRoleService userRoleService = new UserRoleServiceImpl(userRoleRepository);


        // Programa académico
        Program program = new Program(null, "PRG-01", "Tecnología en Sistemas");
        programService.create(program);
        System.out.println(program);

        // Materia
        Subject subject = new Subject(null, "LOG-101", "Lógica de Programación", 3, program.getProgramId());
        subjectService.create(subject);
        System.out.println(subject);

        // Periodo
        Period period = new Period(null, "2026-1",
                LocalDate.of(2026, 1, 15),
                LocalDate.of(2026, 6, 30));
        periodService.create(period);
        System.out.println(period);

        // Grupo
        Group group = new Group(null, "G1A",
                program.getProgramId(),
                period.getPeriodId(),
                "Sábados");
        groupService.create(group);
        System.out.println(group);

        // Relación Grupo - Materia - Docente
        GroupSubject groupSubject = new GroupSubject(
                null,
                group.getGroupId(),
                subject.getSubjectId(),
                1L   // teacherId simulado
        );
        groupSubjectService.create(groupSubject);
        System.out.println(groupSubject);

        // Enrollment
        Enrollment enrollment = new Enrollment(
                null,
                1L, // studentId simulado
                group.getGroupId(),
                "ACTIVE",
                LocalDateTime.now()
        );
        enrollmentService.create(enrollment);
        System.out.println(enrollment);

        // Nota
        Grade grade = new Grade(
                null,
                groupSubject.getGroupSubjectId(),
                1L, // studentId
                4.5,
                "Aprobado"
        );
        gradeService.create(grade);
        System.out.println(grade);

        // Creación de Usuarios nuevos y Roles

        User user = new User(
                null,
                "Rogelia",
                "rogeliastar@cesde.net",
                "Cesde123",
                "ACTIVE",
                LocalDateTime.now()
        );
        userService.create(user);
        System.out.println(user);

        Role role = new Role(null, "ADMIN", "Administrador del sistema");
        roleService.create(role);
        System.out.println(role);

        UserRole userRole = new UserRole(user.getUserId(), role.getRoleId());
        userRoleService.create(userRole);
        System.out.println(userRole);

        // Ejecución para la validación completa

        System.out.println("\n--- LISTADOS FINALES ---");
        programService.getAll().forEach(System.out::println);
        subjectService.getAll().forEach(System.out::println);
        periodService.getAll().forEach(System.out::println);
        groupService.getAll().forEach(System.out::println);
        enrollmentService.getAll().forEach(System.out::println);
        gradeService.getAll().forEach(System.out::println);
        userService.getAll().forEach(System.out::println);
        roleService.getAll().forEach(System.out::println);
        userRoleService.getAll().forEach(System.out::println);

        System.out.println("===== FIN EJECUCIÓN INTEGRADOR =====");
    }
}

