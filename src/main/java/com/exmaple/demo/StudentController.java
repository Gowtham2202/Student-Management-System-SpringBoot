package com.exmaple.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ================= LOGIN =================

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        if(username.equals("admin") && password.equals("admin123")) {
            return "redirect:/dashboard";
        }

        return "login";
    }

    // ================= DASHBOARD =================

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("students",
                studentService.getAllStudents());

        model.addAttribute("totalStudents",
                studentService.getAllStudents().size());

        return "dashboard";
    }

    // ================= ADD STUDENT =================

    @GetMapping("/add-student")
    public String addStudentPage(Model model) {

        model.addAttribute("student", new Student());

        return "add-student";
    }

    @PostMapping("/save-student")
    public String saveStudent(@ModelAttribute Student student) {

        studentService.saveStudent(student);

        return "redirect:/view-students";
    }

    // ================= VIEW STUDENTS =================

    @GetMapping("/view-students")
    public String viewStudents(Model model){

        model.addAttribute("students",
                studentService.getAllStudents());

        return "view-students";

    }

    // ================= EDIT STUDENT =================

    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id,
                              Model model){

        model.addAttribute("student",
                studentService.getStudentById(id));

        return "update-student";

    }

    // ================= UPDATE STUDENT =================

    @PostMapping("/update-student/{id}")
public String updateStudent(@PathVariable Long id,
                            @ModelAttribute Student student) {

        studentService.updateStudent(student);

    return "redirect:/view-students";


    }

    // ================= DELETE STUDENT =================

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id){

        studentService.deleteStudent(id);

        return "redirect:/view-students";

    }
    @GetMapping("/report")
    public String reportPage(Model model) {
        java.util.List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);

        long totalStudents = students.size();
        model.addAttribute("totalStudents", totalStudents);

        double avgAge = students.stream()
                .filter(s -> s.getAge() != null)
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);
        model.addAttribute("averageAge", String.format("%.1f", avgAge));

        java.util.Map<String, Long> deptCounts = students.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        s -> s.getDepartment() == null || s.getDepartment().trim().isEmpty() ? "Unknown" : s.getDepartment(),
                        java.util.stream.Collectors.counting()
                ));
        model.addAttribute("deptCounts", deptCounts);

        return "report";
    }

@GetMapping("/setting")
public String settingsPage() {

    return "setting";

}

    // ================= LOGOUT =================

    @GetMapping("/logout")
    public String logout(){

        return "redirect:/";

    }

}