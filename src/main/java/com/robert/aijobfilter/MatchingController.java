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
//@GetMapping("/skillList")
//public ResponseEntity<List<String>> matchSkills(@RequestParam("resumeSkills") List<String> resumeSkills, @RequestParam("jobSkills") List<String> jobSkills){
//	List<String> skillList = SkillHelper.skillMatcher(resumeSkills, jobSkills);
//	return ResponseEntity.ok(skillList);
//	
//}
	@GetMapping("/ListScore")
	public ResponseEntity<MatchResponse> matchSkills(@RequestParam int jobId, @RequestParam int resumeId){
		MatchResponse matchResponse = matchingService.matchService(jobId, resumeId);
		return ResponseEntity.ok(matchResponse);
		
	}



	
}
