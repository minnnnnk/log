package com.logcli.command;

import com.logcli.filter.LogFilter;
import com.logcli.io.LogStreamer;
import com.logcli.model.LogEntry;
import com.logcli.parser.JsonLogParser;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import java.io.File;
import java.util.function.Consumer;

@Command(name = "filter", description = "로그 파일을 필터링하여 출력합니다.")
public class FilterCommand implements Runnable {

    @Parameters(index = "0", description = "로그 파일 경로 (생략 시 표준 입력 사용)", arity = "0..1")
    private File file;

    @Option(names = {"-l", "--level"}, description = "로그 레벨 (ERROR, INFO, etc.)")
    private String level;

    @Option(names = {"-k", "--keyword"}, description = "포함할 키워드")
    private String keyword;

    @Option(names = {"-p", "--parallel"}, description = "병렬 처리 활성화")
    private boolean parallel;

    @Override
    public void run() {
        try {
            LogStreamer streamer = new LogStreamer(new JsonLogParser());
            LogFilter filter = new LogFilter(level, keyword);

            Consumer<LogEntry> consumer = entry -> {
                if (filter.test(entry)) {
                    System.out.println(entry.rawContent());
                }
            };

            if (file != null) {
                streamer.stream(file, consumer, parallel);
            } else {
                streamer.streamStdin(consumer, parallel);
            }

        } catch (Exception e) {
            System.err.println("에러 발생: " + e.getMessage());
        }
    }
}
