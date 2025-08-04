package com.fieldworkIS.field.student;

import com.fieldworkIS.field.user.AccountStatus;
import com.fieldworkIS.field.user.Role;
import com.fieldworkIS.field.user.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Student registerStudent(Student student) {
        student.setFirstName(student.getFirstName());
        student.setMiddleName(student.getMiddleName());
        student.setLastName(student.getLastName());
        student.setEmail(student.getEmail());
        student.setPhone(student.getPhone());
        student.setUsername(student.getUsername());
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        student.setProgram(student.getProgram());
        student.setRole(Role.STUDENT);
        student.setStatus(AccountStatus.APPROVED);
        return studentRepository.save(student);

    }

    public List<Student> fetchAllStudent() {
        return studentRepository.findAll();
    }
}
