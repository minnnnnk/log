package com.logcli.command;

import com.logcli.analyzer.LogAnalyzer;
import com.logcli.io.LogStreamer;
import com.logcli.parser.JsonLogParser;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import java.io.File;

@Command(name = "stats", description = "로그 통계를 분석하여 출력합니다.")
public class StatsCommand implements Runnable {

    @Parameters(index = "0", description = "로그 파일 경로 (생략 시 표준 입력 사용)", arity = "0..1")
    private File file;

    @Option(names = {"-p", "--parallel"}, description = "병렬 처리 활성화")
    private boolean parallel;

    @Override
    public void run() {
        try {
            LogStreamer streamer = new LogStreamer(new JsonLogParser());
            LogAnalyzer analyzer = new LogAnalyzer();

            if (file != null) {
                streamer.stream(file, analyzer::accept, parallel);
            } else {
                streamer.streamStdin(analyzer::accept, parallel);
            }

            analyzer.getResult().print();

        } catch (Exception e) {
            System.err.println("에러 발생: " + e.getMessage());
        }
    }
}
