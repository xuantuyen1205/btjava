package vn.edu.eaut.bean;

import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

@ManagedBean(name = "studentBean")
@RequestScoped
public class StudentBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String studentId;
    private String fullName;
    private Double attendanceScore;
    private Double midtermScore;
    private Double finalScore;
    private boolean submitted = false;

    public StudentBean() {
    }

    public void calculate() {
        this.submitted = true;
    }

    public void reset() {
        this.studentId = null;
        this.fullName = null;
        this.attendanceScore = null;
        this.midtermScore = null;
        this.finalScore = null;
        this.submitted = false;
    }

    public Double getAverageScore() {
        if (attendanceScore == null || midtermScore == null || finalScore == null) {
            return 0.0;
        }
        double avg = (attendanceScore * 0.10) + (midtermScore * 0.30) + (finalScore * 0.60);
        return Math.round(avg * 100.0) / 100.0;
    }

    public String getGrade() {
        double avg = getAverageScore();
        if (avg >= 8.5) {
            return "A";
        } else if (avg >= 7.0) {
            return "B";
        } else if (avg >= 5.5) {
            return "C";
        } else if (avg >= 4.0) {
            return "D";
        } else {
            return "F";
        }
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Double getAttendanceScore() {
        return attendanceScore;
    }

    public void setAttendanceScore(Double attendanceScore) {
        this.attendanceScore = attendanceScore;
    }

    public Double getMidtermScore() {
        return midtermScore;
    }

    public void setMidtermScore(Double midtermScore) {
        this.midtermScore = midtermScore;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }
}
