package com.robert.aijobfilter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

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
	
	public MatchResult matchService(int jobId, int resumeId){
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResourceNotFoundException("Job with Id: " + jobId + " not found"));
		Resume resume = resumeRepository.findById(resumeId).orElseThrow(() -> new ResourceNotFoundException("Resume with Id: " + resumeId + " not found"));
		
		Set<String> resumeSkills = resume.getSkills().stream()
				.map(sk -> sk.toLowerCase().trim())
				.collect(Collectors.toSet()); //sets don't run until something consumes the stream, so we have to manually turn into a Set so that all the elements are pulled out and put into a result container
		Map<String, String> jobSkills = new LinkedHashMap<>(); //preserves order of the list
		//we choose a map rather than a list in order to keep a normalized form for comparisons with resume, as well as the original to display to the user.
		for(String s : job.getSkills()) {
			jobSkills.putIfAbsent(s.trim().toLowerCase(), s.trim()); //within the foreach, we're going to only insert if they key isnt already there. 
		}
		List<String> matched = new ArrayList<>();
		List<String> missing = new ArrayList<>();
		jobSkills.forEach((key, display) -> {
			if(resumeSkills.contains(key)) {
				matched.add(display);
			}else {
				missing.add(display);
			}
		});
		double score;
		if(jobSkills.isEmpty()) {
			score = 0;
		}else {
			double fraction = (double) matched.size() / jobSkills.size();
			double percentage = fraction * 100;
			score = Math.round(percentage * 10) /10.0;
		}
		return new MatchResult(score, matched, missing);

	}
	
}
