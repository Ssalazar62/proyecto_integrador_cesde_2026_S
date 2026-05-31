package co.edu.cesde.ga.app;

import co.edu.cesde.ga.exception.*;
import co.edu.cesde.ga.models.*;
import co.edu.cesde.ga.repository.impl.*;
import co.edu.cesde.ga.service.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // ── Servicios ──────────────────────────────────────────────
        StudentService studentService   = new StudentService(new StudentRepositoryInMemory());
        TeacherService teacherService   = new TeacherService(new TeacherRepositoryInMemory());
        ProgramService programService   = new ProgramService(new ProgramRepositoryInMemory());
        SubjectService subjectService   = new SubjectService(new SubjectRepositoryInMemory());
        PeriodService  periodService    = new PeriodService(new PeriodRepositoryInMemory());
        GroupService   groupService     = new GroupService(new GroupRepositoryInMemory());
        GroupSubjectService gsService   = new GroupSubjectService(new GroupSubjectRepositoryInMemory());
        EnrollmentService enrollService = new EnrollmentService(new EnrollmentRepositoryInMemory());
        GradeService   gradeService     = new GradeService(new GradeRepositoryInMemory());
        UserService    userService      = new UserService(new UserRepositoryInMemory());
        RoleService    roleService      = new RoleService(new RoleRepositoryInMemory());
        UserRoleService userRoleService = new UserRoleService(new UserRoleRepositoryInMemory());

        System.out.println("=== SISTEMA ACADÉMICO CESDE ===\n");

        // ── 1. Programa ────────────────────────────────────────────
        Program prog = programService.create(new Program(1L, "PRG-01", "Tecnología en Sistemas"));
        System.out.println("✓ Programa creado: " + prog);

        // ── 2. Período ─────────────────────────────────────────────
        Period period = periodService.create(
                new Period(20261L, "2026-1", LocalDate.of(2026, 1, 15), LocalDate.of(2026, 6, 30)));
        System.out.println("✓ Período creado: " + period);

        // ── 3. Docente ─────────────────────────────────────────────
        Teacher teacher = teacherService.create(
                new Teacher(3L, "DOC-01", "70751812", "Jhon", "Salazar", true));
        System.out.println("✓ Docente creado: " + teacher);

        // ── 4. Estudiante ──────────────────────────────────────────
        Student student = studentService.create(
                new Student(2L, "EST-32", "1036657406", "Luisa", "Rodriguez", true, "2000-02-01"));
        System.out.println("✓ Estudiante creado: " + student);

        // ── 5. Materia ─────────────────────────────────────────────
        Subject subject = subjectService.create(
                new Subject(4L, "LOG-101", "Lógica Programación", 3, prog.getProgramId()));
        System.out.println("✓ Materia creada: " + subject);

        // ── 6. Grupo ───────────────────────────────────────────────
        Group group = groupService.create(
                new Group(5L, "G1A", prog.getProgramId(), period.getPeriodId(), "Sábados"));
        System.out.println("✓ Grupo creado: " + group);

        // ── 7. GroupSubject ────────────────────────────────────────
        GroupSubject gs = gsService.create(
                new GroupSubject(6L, group.getGroupId(), subject.getSubjectId(), teacher.getUserID()));
        System.out.println("✓ GroupSubject creado: " + gs);

        // ── 8. Matrícula ───────────────────────────────────────────
        Enrollment enrollment = enrollService.create(
                new Enrollment(7L, student.getUserID(), group.getGroupId(), "ACTIVE", LocalDateTime.now()));
        System.out.println("✓ Matrícula creada: " + enrollment);

        // ── 9. Nota ────────────────────────────────────────────────
        Grade grade = gradeService.create(
                new Grade(8L, gs.getGroupSubjectId(), student.getUserID(), 4.5, "Aprobado"));
        System.out.println("✓ Nota creada: " + grade);

        // ── 10. Usuario y Rol ──────────────────────────────────────
        User user = userService.create(
                new User(9L, "Rogelia", "rogelia@cesde.net", "Cesde123", "ACTIVE", LocalDateTime.now()));
        Role role = roleService.create(new Role(10L, "ADMIN", "Administrador del sistema"));
        UserRole ur = userRoleService.assign(new UserRole(user.getUserId(), role.getRoleId()));
        System.out.println("✓ Usuario: " + user);
        System.out.println("✓ Rol: " + role);
        System.out.println("✓ UserRole asignado: " + ur);

        System.out.println("\n=== PRUEBAS DE VALIDACIONES Y EXCEPCIONES ===\n");

        // ── Validación: estudiante con documento duplicado ─────────
        probar("Duplicar documento de estudiante", () ->
            studentService.create(new Student(99L, "EST-99", "1036657406", "Copia", "Copia", true, "2001-01-01"))
        );

        // ── Validación: nota fuera de rango ────────────────────────
        probar("Nota fuera de rango (6.0)", () ->
            gradeService.create(new Grade(99L, gs.getGroupSubjectId(), 99L, 6.0, "error"))
        );

        // ── Validación: período con fechas invertidas ───────────────
        probar("Período con fechas invertidas", () ->
            periodService.create(new Period(99L, "2099-X",
                    LocalDate.of(2026, 12, 31), LocalDate.of(2026, 1, 1)))
        );

        // ── Validación: email inválido ──────────────────────────────
        probar("Usuario con email inválido", () ->
            userService.create(new User(99L, "test", "no-es-email", "pass123", "ACTIVE", LocalDateTime.now()))
        );

        // ── Validación: buscar ID inexistente ───────────────────────
        probar("Buscar programa inexistente (ID 999)", () ->
            programService.findById(999L)
        );

        // ── Validación: matrícula duplicada ─────────────────────────
        probar("Matricular estudiante dos veces en mismo grupo", () ->
            enrollService.create(new Enrollment(99L, student.getUserID(), group.getGroupId(), "ACTIVE", LocalDateTime.now()))
        );

        // ── Validación: créditos negativos ──────────────────────────
        probar("Materia con créditos negativos", () ->
            subjectService.create(new Subject(99L, "ERR-999", "Materia Mala", -1, prog.getProgramId()))
        );

        System.out.println("\n=== FIN DE PRUEBAS ===");
    }

    /** Ejecuta un bloque y muestra el resultado o la excepción capturada. */
    private static void probar(String descripcion, Runnable accion) {
        System.out.print("▶ " + descripcion + " → ");
        try {
            accion.run();
            System.out.println("SIN ERROR (inesperado)");
        } catch (BusinessException e) {
            System.out.println("✓ Excepción capturada [" + e.getClass().getSimpleName() + "]: " + e.getMessage());
        }
    }
}
