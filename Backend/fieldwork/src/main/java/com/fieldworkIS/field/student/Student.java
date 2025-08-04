package com.fieldworkIS.field.student;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fieldworkIS.field.appLetter.ApplicationLetter;
import com.fieldworkIS.field.feedLetter.FeedbackLetter;
import com.fieldworkIS.field.supervisor.Supervisor;
import com.fieldworkIS.field.user.AccountStatus;
import com.fieldworkIS.field.user.Role;
import com.fieldworkIS.field.user.User;
import jakarta.persistence.*;

import java.util.List;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {

    private String program;
//    private int yearOfStudy;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ApplicationLetter> applicationLetters;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    @JsonIgnore
    private FeedbackLetter feedbackLetter;

    @ManyToOne
    @JoinColumn(name = "supervisor_id")
    @JsonIgnore
    private Supervisor supervisor;

    public Student() {
    }

    public Student(String program, List<ApplicationLetter> applicationLetters, FeedbackLetter feedbackLetter, Supervisor supervisor) {
        this.program = program;
        this.applicationLetters = applicationLetters;
        this.feedbackLetter = feedbackLetter;
        this.supervisor = supervisor;
    }

    public Student(Long id, String email, String phone, String username, String password, String firstName,
                   String middleName, String lastName, Role role, AccountStatus status, String program, List<ApplicationLetter> applicationLetters,
                   FeedbackLetter feedbackLetter, Supervisor supervisor) {
        super(id, email, phone, username, password, firstName, middleName, lastName, role, status);
        this.program = program;
        this.applicationLetters = applicationLetters;
        this.feedbackLetter = feedbackLetter;
        this.supervisor = supervisor;
    }

    // Method to call supervisor
    public Supervisor getSupervisor(){
        return supervisor;
    }

    public void setSupervisor(Supervisor supervisor){
        this.supervisor = supervisor;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }


    public List<ApplicationLetter> getApplicationLetters() {
        return applicationLetters;
    }

    public void setApplicationLetters(List<ApplicationLetter> applicationLetters) {
        this.applicationLetters = applicationLetters;
    }

    public FeedbackLetter getFeedbackLetter() {
        return feedbackLetter;
    }

    public void setFeedbackLetter(FeedbackLetter feedbackLetter) {
        this.feedbackLetter = feedbackLetter;
    }


}
