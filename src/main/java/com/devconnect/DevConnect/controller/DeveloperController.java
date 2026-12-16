package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {
    private final DeveloperService service;
    public DeveloperController(DeveloperService service) { this.service = service; }
    @GetMapping public ResponseEntity<List<DeveloperResponseDTO>> all() { return ResponseEntity.ok(service.getAllDevelopers()); }
    @GetMapping("/search") public ResponseEntity<List<DeveloperResponseDTO>> search(@RequestParam String skill) { return ResponseEntity.ok(service.getDevelopersBySkill(skill)); }
    @GetMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> get(@PathVariable Long id) { return ResponseEntity.ok(service.getDeveloperById(id)); }
    @PostMapping public ResponseEntity<DeveloperResponseDTO> create(@RequestBody CreateDeveloperRequestDTO request) { return ResponseEntity.status(201).body(service.createDeveloper(request)); }
    @PutMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> replace(@PathVariable Long id, @RequestBody UpdateDeveloperRequestDTO request) { return ResponseEntity.ok(service.replaceDeveloper(id, request)); }
    @PatchMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> patch(@PathVariable Long id, @RequestBody PatchDeveloperRequestDTO request) { return ResponseEntity.ok(service.patchDeveloper(id, request)); }
}
