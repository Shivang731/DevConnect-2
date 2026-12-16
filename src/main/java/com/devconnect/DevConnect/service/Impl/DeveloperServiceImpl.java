package com.devconnect.DevConnect.service.Impl;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository repository;
    public DeveloperServiceImpl(DeveloperRepository repository) { this.repository = repository; }
    public List<DeveloperResponseDTO> getAllDevelopers() { return repository.findAll().stream().map(DeveloperResponseDTO::from).toList(); }
    public DeveloperResponseDTO getDeveloperById(Long id) { return DeveloperResponseDTO.from(entity(id)); }
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) { return repository.getDeveloperBySkill(skill).stream().map(DeveloperResponseDTO::from).toList(); }
    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO r) { if (repository.existsByEmailOrPhoneNumber(r.getEmail(), r.getPhoneNumber())) throw new IllegalStateException("Email or phone number is already in use"); Developer d = new Developer(); apply(d, r); return DeveloperResponseDTO.from(repository.save(d)); }
    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO r) { Developer d = entity(id); if ((!r.getEmail().equals(d.getEmail()) || !r.getPhoneNumber().equals(d.getPhoneNumber())) && repository.existsByEmailOrPhoneNumber(r.getEmail(), r.getPhoneNumber())) throw new IllegalStateException("Email or phone number is already in use"); apply(d, r); return DeveloperResponseDTO.from(repository.save(d)); }
    public DeveloperResponseDTO patchDeveloper(Long id, PatchDeveloperRequestDTO r) { Developer d = entity(id); if (r.getName()!=null)d.setName(r.getName()); if(r.getEmail()!=null)d.setEmail(r.getEmail()); if(r.getPhoneNumber()!=null)d.setPhoneNumber(r.getPhoneNumber()); if(r.getBio()!=null)d.setBio(r.getBio()); if(r.getYearsOfExperience()!=null)d.setYearsOfExperience(r.getYearsOfExperience()); if(r.getGithubUrl()!=null)d.setGitHubURL(r.getGithubUrl()); if(r.getLinkedInUrl()!=null)d.setLinkedInURL(r.getLinkedInUrl()); return DeveloperResponseDTO.from(repository.save(d)); }
    private Developer entity(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Developer", "id", id)); }
    private void apply(Developer d, CreateDeveloperRequestDTO r) { d.setName(r.getName()); d.setEmail(r.getEmail()); d.setPhoneNumber(r.getPhoneNumber()); d.setBio(r.getBio()); d.setYearsOfExperience(r.getYearsOfExperience()); d.setGitHubURL(r.getGithubUrl()); d.setLinkedInURL(r.getLinkedInUrl()); }
}
