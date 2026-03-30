package com.logcli.io;

import com.logcli.model.LogEntry;
import com.logcli.parser.LogParser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * 대용량 로그 파일을 스트리밍 처리하는 핵심 클래스
 */
public class LogStreamer {
    private final LogParser parser;

    public LogStreamer(LogParser parser) {
        this.parser = parser;
    }

    public void stream(File file, Consumer<LogEntry> consumer) throws IOException {
        if (!file.exists()) {
            throw new IOException("File not found: " + file.getPath());
        }

        try (Stream<String> lines = Files.lines(file.toPath())) {
            lines.map(parser::parse)
                 .filter(opt -> opt.isPresent())
                 .map(opt -> opt.get())
                 .forEach(consumer);
        }
    }
}
