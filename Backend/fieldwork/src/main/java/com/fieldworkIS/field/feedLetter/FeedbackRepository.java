package com.fieldworkIS.field.feedLetter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<FeedbackLetter, Long> {


//kuvuta rekodi zote za barua pamoja na jina kamili la mwanafunzi
//    @Query(value = """
//        SELECT fl.id                        AS id,
//               fl.file_name                 AS fileName,
//               fl.uploaded_at               AS uploadedAt,
//               CONCAT_WS(' ',
//                 u.first_name,
//                 u.middle_name,
//                 u.last_name)               AS studentFullName
//        FROM feedback_letter fl
//        JOIN student s ON s.id = fl.student_id      -- fl→student
//        JOIN user u    ON u.id = s.id               -- student→user
//        ORDER BY fl.id DESC
//        """,
//            nativeQuery = true)
//    List<LetterInfo> findAllForAdmin();

    @Query(value = """
    SELECT fl.id                        AS id,
           fl.file_name                 AS fileName,
           fl.uploaded_at               AS uploadedAt,
           CONCAT_WS(' ',
             u.first_name,
             u.middle_name,
             u.last_name)              AS studentFullName,
           fl.student_id               AS studentId   -- 🔴 Add this line
    FROM feedback_letter fl
    JOIN student s ON s.id = fl.student_id
    JOIN user u    ON u.id = s.id
    ORDER BY fl.id DESC
    """,
            nativeQuery = true)
    List<LetterInfo> findAllForAdmin();


}
