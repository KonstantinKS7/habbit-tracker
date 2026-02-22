package ru.kpfu.itis.oris_2c_1s_sem_habbit.logger;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

@Slf4j
public class FileLogger implements LoggerI {
    private final BufferedWriter bufferedWriter;
    private final String filePath = "C:/Users/Konstantin/IdeaProjects/Oris/oris_2c_1s_sem_Habbit/logs/tomcat_app_log.txt";

    public FileLogger() throws IOException {

        File file = new File(filePath);

        bufferedWriter = new BufferedWriter(new FileWriter(file, true));

        bufferedWriter.write("=== FileLogger initialized at " + new java.util.Date() + " ===\n");
        bufferedWriter.flush();
    }

    @Override
    public void logging(String message) {
        try {
            bufferedWriter.write(message);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() {
        try {
            bufferedWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
