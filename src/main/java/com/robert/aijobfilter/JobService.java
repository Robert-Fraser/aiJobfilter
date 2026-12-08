package com.robert.aijobfilter;

import java.util.List;


import org.springframework.stereotype.Service;
@Service
public class JobService {
	
	private final JobRepository jobRepository;
	
	public JobService(JobRepository jobRepository) {
		this.jobRepository = jobRepository;
	}
	/*
	 * FOR NOW:
	 * so for this process method we want to get the job 
	 * text which is already done here. 
	 * We then, want to get all the skills from the job
	 * 
	 * LATER:
	 * We then put it in our repository/database
	 */
	public JobResponse process(JobRequest jobRequest) {

		String text = jobRequest.getJobText();

		if (text == null || text.trim().isEmpty()) {
			throw new IllegalArgumentException("Job text can't be empty");
		}
		
		List<String> skills = SkillHelper.getSkills(text);

		Job job = new Job(text, skills);
		jobRepository.save(job);
		
		return new JobResponse("Job Processed");

	}
	public void delete(int id) {
		jobRepository.deleteById(id);
		
	}

//	public List<String> parseSkill(Job job) {
//		List<String> skills = SkillHelper.getSkills(job.getRawJob());
//		job.setSkills(skills);
//		
//		return skills;
//	}
//	public JobService parseSkill(JobRequest request, Job job) {
//		List<String> skills = SkillHelper.getSkills(request.getJobText());
//		
//		job.setSkills(skills);
//		
//		return new JobResponse(skills);
//	}

}
