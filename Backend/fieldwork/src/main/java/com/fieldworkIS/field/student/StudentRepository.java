package com.fieldworkIS.field.student;

import com.fieldworkIS.field.supervisor.Supervisor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findAll();

    Optional<Student> findByUsername(String username);

    List<Student> findBySupervisor(Supervisor supervisor);

    @Query(value = """
    SELECT 
        s.id AS studentId,
        CONCAT_WS(' ', us.first_name, us.middle_name, us.last_name) AS studentName,
        s.program AS program,
        sup.id AS supervisorId,
        CONCAT_WS(' ', su.first_name, su.middle_name, su.last_name) AS supervisorName,
        sup.department AS department
    FROM student s
    JOIN user us ON s.id = us.id
    JOIN supervisor sup ON s.supervisor_id = sup.id
    JOIN user su ON sup.id = su.id
    """, nativeQuery = true)
    List<AssignedStudent> getAssignedStudents();

    @Query(value = """
    SELECT 
        s.id AS studentId,
        CONCAT_WS(' ', u.first_name, u.middle_name, u.last_name) AS studentName,
        s.program AS program
    FROM student s
    JOIN user u ON s.id = u.id
    WHERE s.supervisor_id IS NULL
    """, nativeQuery = true)
    List<UnassignedStudent> getUnassignedStudents();


    List<Student> findBySupervisorId(Long supervisorId);


}
