package ru.kpfu.itis.oris_2c_1s_sem_habbit.logger;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConsoleLogger implements LoggerI {

    @Override
    public void logging(String message) {
        log.info(message);
    }

    @Override
    public void close() {
        System.out.println("Closing Console Logger");
    }
}
