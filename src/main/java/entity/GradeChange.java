package entity;

import java.time.Instant;

public class GradeChange {
    public double value;
    public Instant timestamp;
    public String reason;

    public GradeChange(double value, Instant timestamp, String reason) {
        this.value = value;
        this.timestamp = timestamp;
        this.reason = reason;
    }
}