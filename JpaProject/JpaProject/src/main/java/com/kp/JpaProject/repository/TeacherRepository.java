package com.kp.JpaProject.repository;

import com.kp.JpaProject.entity.Student;
import com.kp.JpaProject.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
