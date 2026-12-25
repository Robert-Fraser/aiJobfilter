package com.robert.aijobfilter;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {
	private final MatchingService matchingService;

	public MatchingController(MatchingService matchingService) {
		this.matchingService = matchingService;
	}

	@GetMapping("/ListScore")
	public ResponseEntity<MatchResult> matchSkills(@RequestParam int jobId, @RequestParam int resumeId) {
		MatchResult matchResult = matchingService.matchService(jobId, resumeId);
		return ResponseEntity.ok(matchResult);

	}

}
