package com.robert.aijobfilter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import dev.langchain4j.model.chat.ChatModel;

import dev.langchain4j.model.ollama.OllamaChatModel;

public class SkillHelper {
	private static final String SKILL_PARSE_PROMPT = """
			List the technical skills in the text below.
			Output only skill names, separated by commas, on one line.
			Each skill is 1 to 4 words, such as a language, framework or tool.
			No headings, project names, links, dates, schools or parentheses.
			Example output: Java, Spring Boot, PostgreSQL, Docker

			Text:
			""";

	public static List<String> getSkills(String rawText) {
		ChatModel skillLLM = OllamaChatModel.builder().baseUrl("http://localhost:11434").modelName("qwen2.5:3b")
				.temperature(0.0).numCtx(8192) /* How many tokens the model can work with at once */
				.build();

		String response = skillLLM.chat(SKILL_PARSE_PROMPT + " " + rawText);

		return Arrays.stream(response.split("[,\\n]")).map(string -> string.trim())
				.filter(string -> !string.isEmpty() && string.length() <= 40).distinct()
				.collect(Collectors.toCollection(() -> new ArrayList<>()))

		;
	}

}
