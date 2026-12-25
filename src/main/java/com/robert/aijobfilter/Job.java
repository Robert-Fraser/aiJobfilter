package com.robert.aijobfilter;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int jobId;

	@Column(columnDefinition = "TEXT")
	private String rawJob;

	@ElementCollection
	@Column(columnDefinition = "TEXT")
	private List<String> skills;

	public Job(String rawJob, List<String> skills) {

		this.rawJob = rawJob;
		this.skills = skills;
	}

	public String getRawJob() {
		return rawJob;
	}

	public int getJobId() {
		return jobId;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;

	}

}
