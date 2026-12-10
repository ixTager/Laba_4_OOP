package log.impl.logger;

import log.Logger;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileLogger extends Logger {
    private final Path filePath;

    public FileLogger() {
        this(Path.of("station.log"));
    }

    public FileLogger(Path filePath) {
        if (filePath == null)
            throw new IllegalArgumentException("FilePath cannot be null");

        this.filePath = filePath;
    }

    @Override
    protected void write(String message) {
        try (BufferedWriter writer =
                     Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(message);
            writer.newLine();
        }
        catch (IOException e) {
            throw new UncheckedIOException("Failed to write log to file: " + filePath, e);
        }
    }
}

