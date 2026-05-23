package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    // NOTE : All the HTML files are shown by String methods

    private final StudentService service;
    public StudentController(StudentService service){
        this.service = service; // this helps to access methods
    }

    @GetMapping("/") // '/' is used to open the website in the home page
    public String home(Model model){
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new student());
        return "index"; // used to return the index file
    }

    @PostMapping("/save")
    public String save(@ModelAttribute student student){
        service.save(student);
        return "redirect:/"; // to display in the same home page
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model){
        student student = service.getById(id);
        model.addAttribute("student", student);
        return "edit"; // this will open the edit.html file
    }

    @PostMapping("/update")
    public String update(@ModelAttribute student student){
        service.save(student);
        return "redirect:/"; // after updating go to home page
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/"; // after deleting go to home page
    }
}
