package com.kp.OnetoOneMapping.dao;

import com.kp.OnetoOneMapping.entity.Course;
import com.kp.OnetoOneMapping.entity.Instructor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository // use so spring can find during component scanning
public class AppDAOImpl implements AppDAO
{
    // define field for entity manager
    private EntityManager entityManager;

    // inject entity manager using constructor injection
    public AppDAOImpl(EntityManager entityManager){
    this.entityManager = entityManager;
    }
    @Override
    @Transactional // Add this since we are persisting the entity
    public void save(Instructor theInstructor) {
      entityManager.persist(theInstructor); // Saves the instructor,
        // This will ALSO save the details object Bcz of CascadeType.All
    }

    public Instructor findInstructorById(int theId){
        return entityManager.find(Instructor.class,theId);
        // This will ALSO retrieve the instructor details object
        // fetch type is eager ... more on fetch types later
    }

    @Override
    @Transactional
    public void deleteInstructor(int theId) {
        // retrieve the instructor
        Instructor tempInstructor = entityManager.find(Instructor.class,theId);
        // delete the instructor
        entityManager.remove(tempInstructor);
        // This will ALSO delete the instructor details object
    }

    @Override
    public List<Course> findCoursesByInstructorIds(int theId){
        //create query
        TypedQuery<Course> query = entityManager.createQuery(
                "from Course where instructor.id =:data", Course.class);
        query.setParameter("data", theId);

        //execute query
        List<Course> courses = query.getResultList();
        return courses;
    }


}
