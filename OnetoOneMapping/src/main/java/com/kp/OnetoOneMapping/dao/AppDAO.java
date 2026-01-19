package com.kp.OnetoOneMapping.dao;

import com.kp.OnetoOneMapping.entity.Course;
import com.kp.OnetoOneMapping.entity.Instructor;
import jakarta.persistence.EntityManager;

import java.util.List;

public interface AppDAO {
    public void save(Instructor theInstructor);

    public Instructor findInstructorById(int theId);

    public void deleteInstructor(int theId);

    public List<Course> findCoursesByInstructorIds(int theId);
}
