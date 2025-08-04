package com.fieldworkIS.field.supervisor;

import com.fieldworkIS.field.student.Student;
import com.fieldworkIS.field.user.AccountStatus;
import com.fieldworkIS.field.user.Role;
import com.fieldworkIS.field.user.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Entity
@DiscriminatorValue("SUPERVISOR")
public class Supervisor extends User {

    private String department;

    @OneToMany(mappedBy = "supervisor", cascade = CascadeType.ALL)
    private List<Student> students;

    public Supervisor() {
        super();
    }

    public Supervisor(String department, List<Student> students) {
        this.department = department;
        this.students = students;
    }

    public Supervisor(Long id, String email, String phone, String username, String password, String firstName, String middleName, String lastName, Role role, AccountStatus status, String department, List<Student> students) {
        super(id, email, phone, username, password, firstName, middleName, lastName, role, status);
        this.department = department;
        this.students = students;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
