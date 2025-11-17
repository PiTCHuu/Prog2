package entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Course {
    private int id;
    private String label;
    private int credits;
    private Teacher teacher;
    private List<Exam> exams = new ArrayList<>();

    public Course(int id, String label, int credits, Teacher teacher) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.teacher = teacher;
    }

    public void addExam(Exam exam) {
        exams.add(exam);
    }

    public double getCourseGrade(Student student, Instant t) {
        double sumWeighted = 0.0;
        double sumCoeff = 0.0;
        for (Exam e : exams) {
            if (e.getDateTime().isAfter(t)) {
                continue;
            }
            double grade = student.getExamGrade(e, t);
            if (grade != -1.0) {
                sumWeighted += grade * e.getCoefficient();
                sumCoeff += e.getCoefficient();
            }
        }
        if (sumCoeff == 0.0) {
            return -1.0;
        }
        return sumWeighted / sumCoeff;
    }

    public int getId() { return id; }
    public String getLabel() { return label; }
    public int getCredits() { return credits; }
    public Teacher getTeacher() { return teacher; }
}