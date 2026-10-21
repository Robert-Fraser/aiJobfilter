package com.robert.aijobfilter;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

	private final ResumeService resumeService;

	public ResumeController(ResumeService resumeService) {
		this.resumeService = resumeService;
	}

	@PostMapping("/process")
	public ResponseEntity<String> processResume(@RequestBody ResumeRequest request) {
		resumeService.process(request);
		return ResponseEntity.ok("Resume Processed");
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
