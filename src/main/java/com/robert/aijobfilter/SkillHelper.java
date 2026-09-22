package com.robert.aijobfilter;

import java.util.Arrays;
import java.util.List;

import dev.langchain4j.model.chat.ChatModel;

import dev.langchain4j.model.ollama.OllamaChatModel;

public class SkillHelper {
	private static final String SKILL_PARSE_PROMPT = "Extract the skills from "
			+ "this text as a comma seperated list. " + "No conversational filler. Text: ";
	private static final String SKILL_MATCH_PROMPT = "Compare the two lists of skills and return "
			+ "a comma seperated list that contains matching,similar &"
			+ " closely related skills. No conversational filler. Text:";
	private static final String MATCH_SCORE_PROMPT = "Compare the two lists of skills and return "
			+ "a Match Score based on the following criteria: "
			+ " -Skills that are the same or closely similar between the job and resume "
			+ "- Ideal Fit (85% =< “Match Score” )\n"
			+ "- Great Fit (65% =< “Match Score” < 85%)\n"
			+ "- Good Fit (45% =< “Match Score” < 65%)\n"
			+ "- Stretch (20% =< “Match Score” < 45%)\n"
			+ "- Incompatible (0% =< “Match Score” < 20%)\n"
			+ ". No conversational filler. Text:";
	public static List<String> getSkills(String rawText) {
		ChatModel skillLLM = OllamaChatModel.builder().baseUrl("http://localhost:11434").modelName("qwen2.5:0.5b")
				.build();
		// model.generate("prompt" + rawtext)

		String finalPrompt = SKILL_PARSE_PROMPT + " " + rawText;
		String response = skillLLM.chat(finalPrompt);
		List<String> skillList = Arrays.asList(response.split(",\\s*"));
		return skillList;
	}

	public static List<String> skillMatcher(List<String> skillListResume, List<String> skillListJob) {
		ChatModel skillLLM = OllamaChatModel.builder().baseUrl("http://localhost:11434").modelName("qwen2.5:0.5b")
				.build();

		String finalPrompt = SKILL_MATCH_PROMPT + " " + skillListResume + skillListJob;
		String response = skillLLM.chat(finalPrompt);
		List<String> matchedSkillList = Arrays.asList(response.split(",\\s*"));
		return matchedSkillList;

	}
	
	public static String matchScore(List<String> skillListResume, List<String> skillListJob) {
		ChatModel skillLLM = OllamaChatModel.builder().baseUrl("http://localhost:11434").modelName("qwen2.5:0.5b")
				.build();
		String finalPrompt = MATCH_SCORE_PROMPT + " " + skillListResume + skillListJob;
		String response = skillLLM.chat(finalPrompt);
		return response;
	}

}
