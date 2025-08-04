package com.fieldworkIS.field.supervisor;

import com.fieldworkIS.field.student.Student;
import com.fieldworkIS.field.student.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supervisor/api")
public class SupervisorController {

    @Autowired
    private SupervisorService supervisorService;

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/registerSupervisor")
    public Supervisor registerSupervisor(@RequestBody Supervisor supervisor){
        return supervisorService.registerSupervisor(supervisor);
    }


    @GetMapping("/supervisors")
    public List<Supervisor> getAllSupervisor(){
        return supervisorService.findAllSupervisor();
    }

//    @GetMapping("/students/{id}")
//    public ResponseEntity<List<Student>> getAssignedStudents(@PathVariable Long id){
//        List<Student> students = studentRepository.findBySupervisorId(id);
//        return ResponseEntity.ok(students);
//    }

    @GetMapping("/students/{id}")
    public List<Student> getAssignedStudents(@PathVariable Long id){
        return supervisorService.getAssignedStudents(id);
    }
}
