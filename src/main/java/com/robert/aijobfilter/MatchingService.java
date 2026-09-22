package com.robert.aijobfilter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MatchingService {
	private final JobRepository jobRepository;
	private final ResumeRepository resumeRepository;
	private final MatchRepository matchRepository;
	
	public MatchingService(JobRepository jobRepository,
			ResumeRepository resumeRepository,
			MatchRepository matchRepository) {
		this.matchRepository = matchRepository;
		this.jobRepository = jobRepository;
		this.resumeRepository = resumeRepository;
	}
	
	public MatchResponse matchService(int jobId, int resumeId){
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResourceNotFoundException("Job with Id: " + jobId + " not found"));
		Resume resume = resumeRepository.findById(resumeId).orElseThrow(() -> new ResourceNotFoundException("Resume with Id: " + resumeId + " not found"));
		

	try {
		List<String> matchList = SkillHelper.skillMatcher(resume.getSkills(), job.getSkills());
		String matchScore = SkillHelper.matchScore(resume.getSkills(), job.getSkills());
		
		MatchResponse matchResponse = new MatchResponse(matchScore,matchList);
		return matchRepository.save(matchResponse);
		}catch(Exception e) {
			throw new JobProcessingException("Failed to calculate match score: " + e.getMessage());
		}
		
		
	}
}
