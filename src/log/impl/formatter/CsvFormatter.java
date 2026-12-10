package log.impl.formatter;

import log.ILogFormatter;
import log.LogEvent;

public class CsvFormatter implements ILogFormatter {
    private String escape(String value) {
        if (value == null)
            throw new IllegalArgumentException("Value cannot be null");

        boolean needsQuotes = value.contains(",")
                || value.contains("\"")
                || value.contains("\n")
                || value.contains("\r");

        String escaped = value.replace("\"", "\"\"");

        return needsQuotes ? "\"" + escaped + "\"" : escaped;
    }

    @Override
    public String format(LogEvent event) {
        if (event == null)
            throw new IllegalArgumentException("Event cannot be null");

        return escape(event.getTimestamp() == null
                ? null : event.getTimestamp().toString()) + ","
                + escape(event.getLevel()) + ","
                + escape(event.getSource()) + ","
                + escape(event.getMessage());
    }
}
