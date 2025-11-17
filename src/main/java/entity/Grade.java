package entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {
    private Student student;
    private Exam exam;
    private List<GradeChange> history = new ArrayList<>();

    public Grade(Student student, Exam exam, double initialValue, Instant initialTime, String initialReason) {
        this.student = student;
        this.exam = exam;
        addChange(initialValue, initialTime, initialReason);
    }

    public void addChange(double value, Instant time, String reason) {
        history.add(new GradeChange(value, time, reason));
    }

    public double getGradeAt(Instant t) {
        GradeChange latest = null;
        for (GradeChange gc : history) {
            if (!gc.timestamp.isAfter(t)) {
                if (latest == null || gc.timestamp.isAfter(latest.timestamp)) {
                    latest = gc;
                }
            }
        }
        if (latest == null) {
            return -1.0;
        }
        return latest.value;
    }
}
