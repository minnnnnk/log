package com.logcli.command;

import com.logcli.filter.LogFilter;
import com.logcli.io.LogStreamer;
import com.logcli.parser.JsonLogParser;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import java.io.File;

@Command(name = "filter", description = "로그 파일을 필터링하여 출력합니다.")
public class FilterCommand implements Runnable {

    @Parameters(index = "0", description = "로그 파일 경로")
    private File file;

    @Option(names = {"-l", "--level"}, description = "로그 레벨 (ERROR, INFO, etc.)")
    private String level;

    @Option(names = {"-k", "--keyword"}, description = "포함할 키워드")
    private String keyword;

    @Override
    public void run() {
        try {
            // MVP에서는 JsonLogParser를 기본으로 사용
            LogStreamer streamer = new LogStreamer(new JsonLogParser());
            LogFilter filter = new LogFilter(level, keyword);

            streamer.stream(file, entry -> {
                if (filter.test(entry)) {
                    // 필터링된 로그의 원본(rawContent)을 출력
                    System.out.println(entry.rawContent());
                }
            });

        } catch (Exception e) {
            System.err.println("에러 발생: " + e.getMessage());
        }
    }
}
