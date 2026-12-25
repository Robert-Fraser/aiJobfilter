package com.robert.aijobfilter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class JobService {

	private final JobRepository jobRepository;

	public JobService(JobRepository jobRepository) {
		this.jobRepository = jobRepository;
	}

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

}
