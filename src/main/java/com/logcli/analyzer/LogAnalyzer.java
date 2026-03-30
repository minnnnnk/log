package com.logcli.analyzer;

import com.logcli.model.LogEntry;
import java.util.HashMap;
import java.util.Map;

/**
 * 로그 데이터를 집계하여 통계를 생성하는 분석기
 */
public class LogAnalyzer {
    private long totalCount = 0;
    private final Map<String, Long> levelCounts = new HashMap<>();

    public void accept(LogEntry entry) {
        totalCount++;
        String level = entry.level().toUpperCase();
        levelCounts.merge(level, 1L, Long::sum);
    }

    public AnalysisResult getResult() {
        return new AnalysisResult(totalCount, Map.copyOf(levelCounts));
    }
}
