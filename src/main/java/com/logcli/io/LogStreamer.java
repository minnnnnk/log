package com.logcli.io;

import com.logcli.model.LogEntry;
import com.logcli.parser.LogParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * 대용량 로그 데이터를 스트리밍 처리하는 핵심 클래스
 */
public class LogStreamer {
    private final LogParser parser;

    public LogStreamer(LogParser parser) {
        this.parser = parser;
    }

    /**
     * 파일에서 로그를 스트리밍합니다.
     * @param parallel 병렬 처리 여부
     */
    public void stream(File file, Consumer<LogEntry> consumer, boolean parallel) throws IOException {
        if (!file.exists()) {
            throw new IOException("File not found: " + file.getPath());
        }

        try (Stream<String> lines = Files.lines(file.toPath())) {
            processStream(parallel ? lines.parallel() : lines, consumer);
        }
    }

    /**
     * 표준 입력(System.in)에서 로그를 스트리밍합니다.
     * @param parallel 병렬 처리 여부
     */
    public void streamStdin(Consumer<LogEntry> consumer, boolean parallel) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             Stream<String> lines = reader.lines()) {
            processStream(parallel ? lines.parallel() : lines, consumer);
        } catch (IOException e) {
            System.err.println("표준 입력 처리 중 에러 발생: " + e.getMessage());
        }
    }

    private void processStream(Stream<String> lines, Consumer<LogEntry> consumer) {
        lines.map(parser::parse)
             .filter(Optional::isPresent)
             .map(Optional::get)
             .forEach(consumer);
    }
}
