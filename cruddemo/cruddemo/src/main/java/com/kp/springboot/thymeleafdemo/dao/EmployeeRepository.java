package com.kp.springboot.thymeleafdemo.dao;

import com.kp.springboot.thymeleafdemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    // that's it ... no need to write any code LOL!

    // add a method to sort by the last name
    public List<Employee> findAllByOrderByLastNameAsc();
    // spring Data JPA will parse the method name looks for specific format and pattern create appropriate query ... behind the scenes
}
