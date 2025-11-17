import entity.*;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class GradeServiceTest {
    @Test
    void testGetExamGrade() {
        Tutor tutor = new Tutor(1, "Tutor", "1", LocalDate.of(1980, 1, 1), "tutor@email.com", "123456789", "Parent");
        Student student = new Student(1, "Student", "2", LocalDate.of(2000, 1, 1), "student@email.com", "987654321", "K1", tutor);
        Teacher teacher = new Teacher(1, "Teacher", "3", LocalDate.of(1970, 1, 1), "teacher@email.com", "111222333", "Back-end");
        Course course = new Course(1, "PROG3", 5, teacher);
        Instant baseTime = Instant.now();
        Exam exam = new Exam(1, "Midterm", course, baseTime.minusSeconds(7200), 2.0);
        course.addExam(exam);

        student.addGrade(exam, 10.0, baseTime.minusSeconds(3600), "Initial grading");
        Grade grade = student.getGrade(exam);
        grade.addChange(12.0, baseTime, "Correction for miscalculation");
        grade.addChange(15.0, baseTime.plusSeconds(3600), "After appeal");

        assertEquals(10.0, GradeService.getExamGrade(exam, student, baseTime.minusSeconds(1)), 0.001);
        assertEquals(12.0, GradeService.getExamGrade(exam, student, baseTime), 0.001);
        assertEquals(12.0, GradeService.getExamGrade(exam, student, baseTime.plusSeconds(3599)), 0.001);
        assertEquals(15.0, GradeService.getExamGrade(exam, student, baseTime.plusSeconds(3600)), 0.001);
    }
    @Test
    void testGetCourseGrade() {
        Tutor tutor = new Tutor(1, "Tutor", "4", LocalDate.of(1980, 1, 1), "tutor@email.com", "123456789", "Parent");
        Student student = new Student(1, "Student", "5", LocalDate.of(2000, 1, 1), "student@email.com", "987654321", "k3", tutor);
        Teacher teacher = new Teacher(1, "Teacher", "6", LocalDate.of(1970, 1, 1), "teacher@email.com", "111222333", "Back-end");
        Course course = new Course(1, "SYS2", 5, teacher);
        Instant baseTime = Instant.now();

        Exam exam1 = new Exam(1, "Quiz1", course, baseTime.minusSeconds(10000), 2.0);
        Exam exam2 = new Exam(2, "Quiz2", course, baseTime.minusSeconds(5000), 3.0);
        Exam exam3 = new Exam(3, "Final", course, baseTime.plusSeconds(10000), 1.0);
        course.addExam(exam1);
        course.addExam(exam2);
        course.addExam(exam3);

        student.addGrade(exam1, 10.0, baseTime.minusSeconds(9000), "Initial");
        student.addGrade(exam2, 15.0, baseTime.minusSeconds(4000), "Initial");

        double expected = (10 * 2 + 15 * 3) / 5.0;
        assertEquals(13.0, GradeService.getCourseGrade(course, student, baseTime), 0.001);

        Instant beforeExam2 = baseTime.minusSeconds(6000);
        assertEquals(10.0, GradeService.getCourseGrade(course, student, beforeExam2), 0.001);

        student.getGrade(exam1).addChange(5.0, baseTime.minusSeconds(2000), "Correction");
        double newExpected = (5 * 2 + 15 * 3) / 5.0;
        assertEquals(11.0, GradeService.getCourseGrade(course, student, baseTime), 0.001);

        Course emptyCourse = new Course(2, "PROG2", 3, teacher);
        assertEquals(-1.0, GradeService.getCourseGrade(emptyCourse, student, baseTime), 0.001);
    }
}
