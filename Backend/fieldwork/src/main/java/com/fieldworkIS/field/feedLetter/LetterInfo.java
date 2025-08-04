package com.fieldworkIS.field.feedLetter;

import java.time.LocalDateTime;

public interface LetterInfo {
    Long getId();
    String getFileName();
    LocalDateTime getUploadedAt();
    String getStudentFullName();
    String getProgram(); //testing
    Long getStudentId();
}
