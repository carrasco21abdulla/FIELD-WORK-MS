package com.fieldworkIS.field.student;

import com.fieldworkIS.field.supervisor.Supervisor;
import com.fieldworkIS.field.supervisor.SupervisorDTO;
import com.fieldworkIS.field.supervisor.SupervisorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/student/api")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SupervisorRepository supervisorRepository;

    @Autowired
    private StudentService studentService;

    @PostMapping("/registerStudent")
    public Student registerStudent(@RequestBody Student student){
        return studentService.registerStudent(student);
    }


    //ASSIGN SUPERVISOR TO STUDENT
    @PutMapping("/assign-supervisor")
    public ResponseEntity<String> assignSupervisor(
            @RequestParam Long studentId,
            @RequestParam Long supervisorId
    ) {
        System.out.println(" Assigning supervisor: studentId=" + studentId + ", supervisorId=" + supervisorId);
        Student student = studentRepository.findById(studentId).orElseThrow();
        Supervisor supervisor = supervisorRepository.findById(supervisorId).orElseThrow();

        student.setSupervisor(supervisor);
        studentRepository.save(student);

        return ResponseEntity.ok("Supervisor assigned successfully.");
    }

    @GetMapping("/assigned")
    public ResponseEntity<List<AssignedStudent>> getAssignedStudents() {
        return ResponseEntity.ok(studentRepository.getAssignedStudents());
    }

    @GetMapping("/unassigned")
    public ResponseEntity<List<UnassignedStudent>> getUnassignedStudents() {
        return ResponseEntity.ok(studentRepository.getUnassignedStudents());
    }

    @GetMapping("/students")
    public List<Student> fetchAllStudent(){
        return studentService.fetchAllStudent();
    }

    //To get Supervisor info (in student dashboard)
    @GetMapping("/supervisor-info/{studentId}")
    public ResponseEntity<SupervisorDTO> getAssignedSupervisor(@PathVariable Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Supervisor supervisor = student.getSupervisor();

        if (supervisor == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(new SupervisorDTO(supervisor));
    }




    //LIST OF STUDENT to SUPERVISOR
//    @GetMapping("/supervisor/{id}/students")
//    public List<Student> getStudentsBySupervisor(@PathVariable Long id) {
//        Supervisor supervisor = supervisorRepository.findById(id).orElseThrow();
//        return studentRepository.findBySupervisor(supervisor);
//    }



}
