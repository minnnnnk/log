package com.logcli.command;

import com.logcli.analyzer.LogAnalyzer;
import com.logcli.io.LogStreamer;
import com.logcli.parser.JsonLogParser;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
import java.io.File;

@Command(name = "stats", description = "로그 통계를 분석하여 출력합니다.")
public class StatsCommand implements Runnable {

    @Parameters(index = "0", description = "로그 파일 경로")
    private File file;

    @Override
    public void run() {
        try {
            // MVP에서는 JsonLogParser를 기본으로 사용
            LogStreamer streamer = new LogStreamer(new JsonLogParser());
            LogAnalyzer analyzer = new LogAnalyzer();

            streamer.stream(file, analyzer::accept);

            // 분석 결과 출력
            analyzer.getResult().print();

        } catch (Exception e) {
            System.err.println("에러 발생: " + e.getMessage());
        }
    }
}
