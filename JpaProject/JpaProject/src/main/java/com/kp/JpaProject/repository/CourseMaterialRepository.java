package com.kp.JpaProject.repository;

import com.kp.JpaProject.entity.Course;
import com.kp.JpaProject.entity.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial,Long> {
}
