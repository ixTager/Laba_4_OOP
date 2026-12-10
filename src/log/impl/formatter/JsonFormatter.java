package log.impl.formatter;

import log.ILogFormatter;
import log.LogEvent;

public class JsonFormatter implements ILogFormatter {
    @Override
    public String format(LogEvent event) {
        if (event == null)
            throw new IllegalArgumentException("Event cannot be null");

        return "{"
                + "\"timestamp\":" + toJson(event.getTimestamp() == null
                ? null : event.getTimestamp().toString()) + ","
                + "\"level\":" + toJson(event.getLevel()) + ","
                + "\"source\":" + toJson(event.getSource()) + ","
                + "\"message\":" + toJson(event.getMessage())
                + "}";
    }

    private String toJson(String value) {
        if (value == null)
            throw new IllegalArgumentException("Value cannot be null");

        StringBuilder result = new StringBuilder("\"");

        for (char c : value.toCharArray()) {
            switch (c) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\b' -> result.append("\\b");
                case '\f' -> result.append("\\f");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> {
                    if (c < 0x20) {
                        result.append(String.format("\\u%04x", (int) c));
                    } else {
                        result.append(c);
                    }
                }
            }
        }

        return result.append('"').toString();
    }
}
