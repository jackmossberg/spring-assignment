package org.example.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/computers")
public class ComputerController {
    @Autowired
    private ComputerRepo computerRepo;

    @GetMapping
    public List<Computer> getAll() {
        return computerRepo.findAll();
    }

    @PostMapping
    public Computer create(@RequestBody Computer computer) {
        return computerRepo.save(computer);
    }

    @GetMapping("/{id}")
    public Computer get(@PathVariable Long id) {
        return computerRepo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Computer update(@PathVariable Long id, @RequestBody Computer update_computer) {
        return computerRepo.findById(id)
                .map(computer -> {
                    computer.setUsername(update_computer.getUsername());
                    computer.setWarrantyAge(update_computer.getWarrantyAge());
                    return computerRepo.save(computer);
                })
                .orElseGet(() -> {
                    update_computer.setId(id);
                    return computerRepo.save(update_computer);
                });
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        computerRepo.deleteById(id);
    }
}
