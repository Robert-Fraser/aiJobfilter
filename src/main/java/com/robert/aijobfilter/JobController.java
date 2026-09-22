package com.robert.aijobfilter;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/job")
public class JobController {
	private final JobService jobService;
	
	public JobController(JobService jobService) {
		this.jobService = jobService;
	}
	
	@PostMapping("/process")
	public ResponseEntity<String> processJob(@RequestBody JobRequest request){
		jobService.process(request);
		return ResponseEntity.ok("Job Processed");
	}
//	@GetMapping("/jobSkills")
//	public ResponseEntity<List<String>> getSkills(@RequestBody Job job) {
//		
//		List<String> skills = jobService.parseSkill(job);
//		
//		return ResponseEntity.ok(skills);
//	}
//	@GetMapping("/jobSkills")
//	public ResponseEntity<JobService> getSkills(@RequestBody JobRequest request, @RequestBody Job job) {
//		
//		JobService skills = jobService.parseSkill(request, job);
//		
//		return ResponseEntity.ok(skills);
//	}
}

