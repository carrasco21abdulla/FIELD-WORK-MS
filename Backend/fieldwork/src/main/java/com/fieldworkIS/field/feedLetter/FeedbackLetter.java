package com.fieldworkIS.field.feedLetter;

import com.fieldworkIS.field.student.Student;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class FeedbackLetter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private LocalDateTime uploadedAt;

    @Lob
    private byte[] data;


    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public FeedbackLetter(Long id, String fileName, byte[] data, Student student) {
        this.id = id;
        this.fileName = fileName;
        this.data = data;
        this.student = student;
    }

    public FeedbackLetter() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @PrePersist
    private void onCreate() {
        if (uploadedAt == null) uploadedAt = LocalDateTime.now();
    }

}
