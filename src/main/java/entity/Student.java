package entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;

public class Student extends Person {
    private String groupe;
    private Tutor tuteur;
    private Map<Exam, Grade> examGrades = new HashMap<>();

    public Student(int id, String nom, String prenom, LocalDate dateNaissance, String email, String telephone, String groupe, Tutor tuteur) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.groupe = groupe;
        this.tuteur = tuteur;
    }

    public void addGrade(Exam exam, double initialValue, Instant initialTime, String initialReason) {
        Grade grade = new Grade(this, exam, initialValue, initialTime, initialReason);
        examGrades.put(exam, grade);
    }

    public Grade getGrade(Exam exam) {
        return examGrades.get(exam);
    }

    public double getExamGrade(Exam exam, Instant t) {
        Grade g = getGrade(exam);
        if (g == null) {
            return -1.0;
        }
        return g.getGradeAt(t);
    }

    public String getGroupe() { return groupe; }
    public Tutor getTuteur() { return tuteur; }
}
