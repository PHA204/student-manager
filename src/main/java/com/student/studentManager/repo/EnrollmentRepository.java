package com.student.studentManager.repo;

import com.student.studentManager.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    @Query("SELECT e FROM Enrollment e WHERE " +
           "(:studentName IS NULL OR e.student.name LIKE %:studentName%) AND " +
           "(:courseName IS NULL OR e.course.courseName LIKE %:courseName%) AND " +
           "(:semester IS NULL OR e.semester LIKE %:semester%)")
    List<Enrollment> searchEnrollments(
        @Param("studentName") String studentName,
        @Param("courseName") String courseName,
        @Param("semester") String semester
    );
}