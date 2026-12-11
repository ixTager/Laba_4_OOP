package log.impl.formatter;

import log.ILogFormatter;
import log.LogEvent;

public class CsvFormatter implements ILogFormatter {
    private String sanitize(String value) {
        if (value == null)
            return "";

        return value
                .replace(';', ' ')
                .replace('\n', ' ')
                .replace('\r', ' ');
    }

    @Override
    public String format(LogEvent event) {
        if (event == null)
            throw new IllegalArgumentException("Event cannot be null");

        return String.format("%s;%s;%s;%s",
                sanitize(event.getTimestamp() == null
                        ? null : event.getTimestamp().toString()),
                sanitize(event.getLevel()),
                sanitize(event.getSource()),
                sanitize(event.getMessage()));
    }
}
