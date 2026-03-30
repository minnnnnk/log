package com.logcli.analyzer;

import java.util.Map;

/**
 * 분석 결과 데이터 객체
 */
public record AnalysisResult(
    long totalCount,
    Map<String, Long> levelCounts
) {
    public void print() {
        System.out.println("========================================");
        System.out.println(" 로그 분석 결과");
        System.out.println("========================================");
        System.out.println(" 전체 로그 개수: " + totalCount);
        System.out.println("----------------------------------------");
        System.out.println(" [레벨별 통계]");
        levelCounts.forEach((lvl, count) -> 
            System.out.printf(" - %-10s: %d\n", lvl, count)
        );
        System.out.println("========================================");
    }
}
