package com.logcli.parser;

import com.logcli.model.LogEntry;
import java.util.Optional;

public interface LogParser {
    /**
     * 로그 한 줄을 파싱하여 LogEntry 객체로 반환합니다.
     * 파싱할 수 없는 형식인 경우 Optional.empty()를 반환합니다.
     */
    Optional<LogEntry> parse(String line);
}
