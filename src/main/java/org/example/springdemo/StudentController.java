package org.example.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentRepo studentRepo;

    @GetMapping
    public List<Student> getAll() {
        return studentRepo.findAll();
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return studentRepo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student update_student) {
        return studentRepo.findById(id)
                .map(student -> {
                    student.setName(update_student.getName());
                    student.setAge(update_student.getAge());
                    return studentRepo.save(student);
                })
                .orElseGet(() -> {
                    update_student.setId(id);
                    return studentRepo.save(update_student);
                });
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentRepo.deleteById(id);
    }
}
