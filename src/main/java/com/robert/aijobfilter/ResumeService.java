package com.robert.aijobfilter;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ResumeService {
	
	private final ResumeRepository resumeRepository;
	public ResumeService(ResumeRepository resumeRepository) {
	
		this.resumeRepository = resumeRepository;
	}
	
	public ResumeResponse process(ResumeRequest request) {

		String text = request.getResumeText();
		if (text == null || text.trim().isEmpty()) {
			throw new IllegalArgumentException("Resume text cannot be empty");
		}

		List<String> skills = SkillHelper.getSkills(text);
		

		Resume resume = new Resume(text, skills);
		resumeRepository.save(resume);

		return new ResumeResponse("Resume recieved");
	}

	public void delete(int id) {
		resumeRepository.deleteById(id);
		
	}

//	public List<String> parseSkill(Resume resume) {
//		
//		List<String> skills = SkillHelper.getSkills(resume.getRawResume());
//		resume.setSkills(skills);
//		return skills;
//	}
}
