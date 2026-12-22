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
@RequestMapping("/api/job")
public class JobController {
	private final JobService jobService;
	private final JobRepository jobRepository;
	
	public JobController(JobService jobService, JobRepository jobRepository) {
		this.jobService = jobService;
		this.jobRepository = jobRepository;
		
	}
	
	@PostMapping("/process")
	public ResponseEntity<String> processJob(@RequestBody JobRequest request){
		jobService.process(request);
		return ResponseEntity.ok("Job Processed");
	}
	
	@GetMapping("/jobList")
	public List<Map<String, Object>> listJobs(){
		return jobRepository.findAll().stream()
				.map(job -> Map.<String, Object>of(
						"jobId", job.getJobId(),
						"preview", job.getRawJob().substring(0, Math.min(80, job.getRawJob().length()))
						))
						.toList();
				
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Map<String,Object>> getJob(@PathVariable int id){
		return jobRepository.findById(id)
				.map(job -> ResponseEntity.ok(Map.<String, Object>of(
						"jobId", job.getJobId(),
						"rawJob", job.getRawJob())))
				.orElse(ResponseEntity.notFound().build());
						
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteJob(@PathVariable int id){
		jobService.delete(id);
		return ResponseEntity.ok("Job Deleted");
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

