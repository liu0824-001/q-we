package com.example.redisdemo.controller;

import com.example.redisdemo.entity.Resident;
import com.example.redisdemo.service.ResidentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/residents")
public class ResidentController {

    private final ResidentService residentService;

    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @GetMapping
    public List<Resident> getAll() {
        return residentService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resident> getById(@PathVariable Long id) {
        Resident resident = residentService.getById(id);
        if (resident == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resident);
    }

    @PostMapping
    public Resident create(@RequestBody Resident resident) {
        return residentService.create(resident);
    }

    @PutMapping("/{id}")
    public Resident update(@PathVariable Long id, @RequestBody Resident resident) {
        resident.setId(id);
        return residentService.update(resident);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        residentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
