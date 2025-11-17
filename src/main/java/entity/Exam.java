package entity;

import java.time.Instant;

public class Exam {
    private int id;
    private String titre;
    private Course course;
    private Instant dateTime;
    private double coefficient;

    public Exam(int id, String titre, Course course, Instant dateTime, double coefficient) {
        this.id = id;
        this.titre = titre;
        this.course = course;
        this.dateTime = dateTime;
        this.coefficient = coefficient;
    }

    public Instant getDateTime() {
        return dateTime;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public Course getCourse() { return course; }
}
