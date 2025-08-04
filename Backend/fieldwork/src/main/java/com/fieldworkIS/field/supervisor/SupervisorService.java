package com.fieldworkIS.field.supervisor;

import com.fieldworkIS.field.student.Student;
import com.fieldworkIS.field.student.StudentRepository;
import com.fieldworkIS.field.user.AccountStatus;
import com.fieldworkIS.field.user.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupervisorService {

    @Autowired
    private SupervisorRepository supervisorRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Supervisor> findAllSupervisor() {
        return supervisorRepository.findAll();
    }

    public Supervisor registerSupervisor(Supervisor supervisor) {
        supervisor.setFirstName(supervisor.getFirstName());
        supervisor.setMiddleName(supervisor.getMiddleName());
        supervisor.setLastName(supervisor.getLastName());
        supervisor.setEmail(supervisor.getEmail());
        supervisor.setPhone(supervisor.getPhone());
        supervisor.setUsername(supervisor.getUsername());
        supervisor.setPassword(passwordEncoder.encode(supervisor.getPassword()));
        supervisor.setRole(Role.STUDENT);
        supervisor.setStatus(AccountStatus.PENDING);
        return supervisorRepository.save(supervisor);
    }

    public List<Student> getAssignedStudents(Long id) {
        return studentRepository.findBySupervisorId(id);
    }
}
