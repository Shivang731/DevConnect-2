package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service){this.service=service;}
    @GetMapping public ResponseEntity<List<ProjectResponseDTO>> all(){return ResponseEntity.ok(service.getAllProjects());}
    @GetMapping("/search") public ResponseEntity<List<ProjectResponseDTO>> search(@RequestParam String skill){return ResponseEntity.ok(service.getProjectsBySkill(skill));}
    @GetMapping("/developers/{id}") public ResponseEntity<List<ProjectResponseDTO>> byDeveloper(@PathVariable Long id){return ResponseEntity.ok(service.getProjectsByDeveloperId(id));}
    @GetMapping("/{id}") public ResponseEntity<ProjectResponseDTO> get(@PathVariable Long id){return ResponseEntity.ok(service.getProjectById(id));}
    @PostMapping public ResponseEntity<ProjectResponseDTO> create(@RequestBody CreateProjectRequestDTO r){return ResponseEntity.status(201).body(service.createProject(r));}
    @PutMapping("/{id}") public ResponseEntity<ProjectResponseDTO> replace(@PathVariable Long id,@RequestBody UpdateProjectRequestDTO r){return ResponseEntity.ok(service.replaceProject(id,r));}
    @PatchMapping("/{id}") public ResponseEntity<ProjectResponseDTO> patch(@PathVariable Long id,@RequestBody PatchProjectRequestDTO r){return ResponseEntity.ok(service.patchProject(id,r));}
}
