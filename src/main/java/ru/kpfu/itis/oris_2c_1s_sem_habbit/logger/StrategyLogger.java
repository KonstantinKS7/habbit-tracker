package ru.kpfu.itis.oris_2c_1s_sem_habbit.logger;

import lombok.AllArgsConstructor;

import java.io.IOException;
import java.util.Properties;

@AllArgsConstructor
public class StrategyLogger {
    private static LoggerI logger;

    public static LoggerI getLoggerType(String loggerStrategy) throws IOException {
        logger = null;
        if (loggerStrategy.equals("file")) {
            logger = new FileLogger();
        } else {
            logger = new ConsoleLogger();
        }
        return logger;
    }
}
