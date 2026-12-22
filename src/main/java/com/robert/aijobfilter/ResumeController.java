package com.robert.aijobfilter;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

	private final ResumeService resumeService;
	private final ResumeRepository resumeRepository;
	
	public ResumeController(ResumeService resumeService, ResumeRepository resumeRepository) {
		this.resumeService = resumeService;
		this.resumeRepository = resumeRepository;
	}

	@PostMapping("/process")
	public ResponseEntity<String> processResume(@RequestBody ResumeRequest request) {
		resumeService.process(request);
		return ResponseEntity.ok("Resume Processed");
	}
	
	@GetMapping("/resumeList")
	public List<Map<String, Object>> listResumes(){
		return resumeRepository.findAll().stream()
				.map(resume -> Map.<String, Object>of(
						"resumeId", resume.getResumeId(),
						"preview", resume.getRawResume().substring(0, Math.min(80, resume.getRawResume().length()))
						))
						.toList();
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Map<String,Object>> getResume(@PathVariable int id){
		return resumeRepository.findById(id)
				.map(resume -> ResponseEntity.ok(Map.<String,Object>of(
						"resumeId", resume.getResumeId(),
						"rawResume", resume.getRawResume())))
				.orElse(ResponseEntity.notFound().build());
	}

				//we use "Math.min" to choose the smaller of the values. either an 80 character string, or the whole string
				//if its less than 80
				//if we just use "80" without using math.min and the ("rawResume" > 80) we will get an out of bounds exception

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteResume(@PathVariable int id){
		resumeService.delete(id);
		return ResponseEntity.ok("Resume Deleted");
	}

//	@GetMapping("/resumeSkills")
//	public ResponseEntity<List<String>> getSkills(@RequestBody Resume resume) {
//		List<String> skills = resumeService.parseSkill(resume);
//
//		return ResponseEntity.ok(skills);
//	}
	/*
	 * receive request convert json into java object call service layer returns json
	 * response
	 */
}
