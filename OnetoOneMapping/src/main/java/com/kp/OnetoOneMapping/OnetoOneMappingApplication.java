package com.kp.OnetoOneMapping;

import com.kp.OnetoOneMapping.dao.AppDAO;
import com.kp.OnetoOneMapping.dao.AppDAOImpl;
import com.kp.OnetoOneMapping.entity.Course;
import com.kp.OnetoOneMapping.entity.Instructor;
import com.kp.OnetoOneMapping.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class OnetoOneMappingApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnetoOneMappingApplication.class, args);

	}
    @Bean //Executed after the Spring Bean Have Been Loaded
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
       return runner -> {
//           createInstructor(appDAO);
//            findInstance(appDAO);
//           deleteInstructor(appDAO); 
//           createInstructorWithCourses(appDAO);
//           findInstructorWithCourses(appDAO);
           findCoursesForInstructor(appDAO);
       }; // this method is annotated with the bean annotation.
        // Spring will inject the App DAO automatically
    }

    private void findCoursesForInstructor(AppDAO appDAO) {
        int theId = 4;

        //find the instructor
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        // Since fetch type for courses is lazy
        // this will retrieve the instructor WITHOUT courses
        System.out.println("tempInstructor: " + tempInstructor);

        //find courses for instructor
        List<Course> courses = appDAO.findCoursesByInstructorIds(theId);

        // associate the object
        tempInstructor.setCourses(courses);

        System.out.println("the associated courses: "+ tempInstructor.getCourses());
    }

    private void findInstructorWithCourses(AppDAO appDAO) {
        int theId = 5;
        System.out.println("Finding instructor id: "+ theId);

        // Only loads the instructor
        // Does NOT load the courses since they are lazy loaded
        Instructor tempInstructor = appDAO.findInstructorById(theId);
if (tempInstructor == null){
    System.out.println("Data is not found for Id: "+theId);
}else {
    System.out.println("tempInstructor: "+ tempInstructor);
    System.out.println("the associated courses: "+tempInstructor.getCourses());
}


    }

    private void createInstructorWithCourses(AppDAO appDAO){
        // create the instructor
        Instructor tempInstructor =
                new Instructor("Rohit","Sharma","sharmarohit@gmail.com");

        // create the instructor detail
        InstructorDetail tempInstructorDetail = new
                InstructorDetail("http://www.google.com//cricket","Love to Play Cricket");

        // we have two independent object new to associate these objects together.
        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Course tempcourse1 =  new Course("Cricket - Ultimate Tech 2025");

        tempInstructor.add(tempcourse1);

        // save the instructor
        // NOTE: this will ALSO save the courses
        // because of CascadeType.PERSIST
        System.out.println("Saving instructor: "+tempInstructor);
        System.out.println("The Course: "+tempInstructor.getCourses());
        appDAO.save(tempInstructor);
    }

    private void deleteInstructor(AppDAO appDAO){
        int theId = 2;
        System.out.println("Deleting instance id: "+ theId);
        appDAO.deleteInstructor(theId);
    }

    private void findInstance(AppDAO appDAO){
        int theId = 1;
        System.out.println("Finding instructor id:" +theId);

        Instructor TempInstructor = appDAO.findInstructorById(theId);
        System.out.println("TempInstructor: "+TempInstructor);
        System.out.println("the associate instructorDetail only: "+ TempInstructor.getInstructorDetail());
    }

    private void createInstructor(AppDAO appDAO){
        // create the instructor
        Instructor tempInstructor = new Instructor("Umag","Sarkar","John@gmail.com");

        // create the instructor detail
        InstructorDetail tempInstructorDetail = new
                InstructorDetail("http://www.google.com/youtube","Love to Laundiya wazi");

        // we have two independent object new to associate these objects together.
        tempInstructor.setInstructorDetail(tempInstructorDetail);

        // save the instructor
        // NOTE: this will ALSO save the details object
        System.out.println("Saving instructor: "+tempInstructor);
        appDAO.save(tempInstructor);
    }
}
