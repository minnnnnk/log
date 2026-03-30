package com.logcli.analyzer;

import com.logcli.model.LogEntry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Collectors;

/**
 * 로그 데이터를 집계하여 통계를 생성하는 분석기 (Thread-safe)
 */
public class LogAnalyzer {
    private final LongAdder totalCount = new LongAdder();
    private final LongAdder errorCount = new LongAdder();
    private final ConcurrentMap<String, LongAdder> levelCounts = new ConcurrentHashMap<>();

    public void accept(LogEntry entry) {
        totalCount.increment();
        String level = entry.level().toUpperCase();
        
        levelCounts.computeIfAbsent(level, k -> new LongAdder()).increment();
        
        if ("ERROR".equals(level)) {
            errorCount.increment();
        }
    }

    public AnalysisResult getResult() {
        Map<String, Long> finalCounts = levelCounts.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().sum()
            ));
            
        return new AnalysisResult(totalCount.sum(), errorCount.sum(), finalCounts);
    }
}
