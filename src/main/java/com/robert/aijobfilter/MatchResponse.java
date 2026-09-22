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
public class MatchResponse {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int matchId;
	
	@Column(length = 2000)
	private String matchScore;
	
	@ElementCollection
	private List<String> matchList;
	
	
	public MatchResponse(String matchScore, List<String> matchList) {
		
		this.matchScore = matchScore;
		this.matchList = matchList;
	}

	public String getMatchScore() {
		return matchScore;
	}

	public List<String> getMatchList() {
		return matchList;
	}

	public int getMatchId() {
		return matchId;
	}
	
}
