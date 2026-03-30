package com.logcli;

import com.logcli.command.FilterCommand;
import com.logcli.command.StatsCommand;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "logcli",
         mixinStandardHelpOptions = true,
         version = "logcli 1.0",
         description = "대용량 로그 필터링 및 분석 도구",
         subcommands = {
             FilterCommand.class,
             StatsCommand.class
         })
public class LogCliApp implements Runnable {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new LogCliApp()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        // 하위 명령어 없이 logcli만 실행했을 때 도움말 출력
        new CommandLine(this).usage(System.out);
    }
}
