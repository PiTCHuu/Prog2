package entity;

import java.time.Instant;

public class GradeService {
    public static double getExamGrade(Exam exam, Student student, Instant t) {
        return student.getExamGrade(exam, t);
    }

    public static double getCourseGrade(Course course, Student student, Instant t) {
        return course.getCourseGrade(student, t);
    }
}
