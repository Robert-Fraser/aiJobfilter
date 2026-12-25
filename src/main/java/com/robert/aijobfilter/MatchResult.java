package com.robert.aijobfilter;

import java.util.List;

public record MatchResult(double matchScore, List<String> matchList, List<String> missingList) {
}
