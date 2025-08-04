package com.fieldworkIS.field.feedLetter;

import com.fieldworkIS.field.student.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public FeedbackLetter storeFile(MultipartFile file, Student student) {
        try {
            FeedbackLetter letter = new FeedbackLetter();
            letter.setFileName(file.getOriginalFilename());
            letter.setData(file.getBytes()); // Save file content
            letter.setStudent(student);      // Associate with student

            return feedbackRepository.save(letter);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }

    public List<LetterInfo> listAllLetters() {
        return feedbackRepository.findAllForAdmin();
    }


}
