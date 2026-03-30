package com.logcli.model;

import java.time.LocalDateTime;

/**
 * 로그의 최소 단위 데이터 객체
 */
public record LogEntry(
    LocalDateTime timestamp,
    String level,
    String message,
    String rawContent
) {}
