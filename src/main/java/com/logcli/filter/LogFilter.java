package com.logcli.filter;

import com.logcli.model.LogEntry;
import java.util.function.Predicate;

/**
 * 로그 필터링 로직 (Level, Keyword 등)
 */
public class LogFilter implements Predicate<LogEntry> {
    private final String level;
    private final String keyword;

    public LogFilter(String level, String keyword) {
        this.level = level != null ? level.toUpperCase() : null;
        this.keyword = keyword;
    }

    @Override
    public boolean test(LogEntry entry) {
        // Level 필터
        if (level != null && !entry.level().toUpperCase().equals(level)) {
            return false;
        }

        // Keyword 필터
        if (keyword != null && !entry.message().contains(keyword) && !entry.rawContent().contains(keyword)) {
            return false;
        }

        return true;
    }
}
