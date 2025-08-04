package com.fieldworkIS.field.feedLetter;

import com.fieldworkIS.field.student.Student;
import com.fieldworkIS.field.student.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/feedback/api")
public class FeedBackController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/upload/{studentId}")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file,
                                        @PathVariable Long studentId) throws IOException {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) return ResponseEntity.notFound().build();

        FeedbackLetter saved = feedbackService.storeFile(file, studentOpt.get());
        return ResponseEntity.ok("Successfuly Uploaded: " + saved.getFileName());
    }


    //kuona file iliotumwa na mtu alietuma
    @GetMapping("/display_letter")
//    @PreAuthorize("hasRole('ADMIN')")
    public List<LetterInfo> listForAdmin() {
        return feedbackService.listAllLetters();
    }

    //ku view letter
    @GetMapping("/{id}/view")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPERVISOR')")
    public ResponseEntity<byte[]> view(@PathVariable Long id) {

        FeedbackLetter fl = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // If you want to restrict supervisors to “their” students only, add your check here.

        return ResponseEntity.ok()
                // “inline” tells the browser to render, not download
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + fl.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)   // adjust if you ever store other types
                .contentLength(fl.getData().length)
                .body(fl.getData());
    }





}
