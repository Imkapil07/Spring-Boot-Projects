package com.kp.validationDemo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CourseCodeConstraintValidator implements ConstraintValidator<CourseCode,String> {

    private String coursePrefix;
    @Override
    public void initialize(CourseCode theCourseCode) {
        coursePrefix = theCourseCode.value(); //value in custom annotation
    }

    @Override // theCode is HTML form data entered by the user and other is you can place additional error messages here
    public boolean isValid(String theCode, ConstraintValidatorContext constraintValidatorContext) {
       boolean result; //  Validation logic - test if the form data starts with our course prefix
        if(theCode != null){ // check to null
            result = theCode.startsWith(coursePrefix);
        }else {
            result = true;
        }
        return result;
    }
}

