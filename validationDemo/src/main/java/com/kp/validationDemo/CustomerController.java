package com.kp.validationDemo;

import jakarta.validation.Valid;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CustomerController {

    @GetMapping("/")
    public String showForm(Model theModel){
        theModel.addAttribute("customer", new Customer());
      return "customer-form";
    }

    @PostMapping("/processForm")
    public String processForm(    // Model attribute name
            @Valid @ModelAttribute("customer") Customer thCustomer,
            //Tell Spring perform validation Rules are define in Customer class
            BindingResult theBindingResult)
            // The Results of validation
    {
        if(theBindingResult.hasErrors()){
            return "customer-form";
        }else{
            return "customer-confirmation";
        }
    }

    @InitBinder
    public void intiBinder(WebDataBinder webDataBinder){
        // Its a class thats defined in Spring API and true means trim to null.
        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        // This meaning for every string class apply the StringTrimmerEditor
        webDataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
    }
}
