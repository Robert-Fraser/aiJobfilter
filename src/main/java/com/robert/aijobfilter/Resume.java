package com.robert.aijobfilter;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;

//import java.util.Date;
@Entity
@NoArgsConstructor
public class Resume {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // This will automatically give us an iterated ID. Java sends the object data to postgresql with id empty and fills it in based on its internal counter
	private int resumeId;

	private String rawResume;
	
	@ElementCollection
	private List<String> skills;
//	private Date dateUpdated;
	
	/*
	 * we need to parse skills from resume and job
	 * resume skills dont change everytime so whichever
	 * is the last stored "raw resume" version can be 
	 * compared the the current job
	 */
//	
//	public Resume(String rawResume) {
//		
//		this.rawResume = rawResume;
//	}
	public Resume() {}
	public Resume(String rawResume, List<String> skills) {
		
		this.rawResume = rawResume;
		this.skills = skills;
	}
	public String getRawResume() {
		return rawResume;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	

	public int getResumeId() {
		return resumeId;
	}
	public List<String> getSkills() {
		return skills;
	}


}
