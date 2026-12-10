package log.impl.formatter;

import log.ILogFormatter;
import log.LogEvent;

public class TextFormatter implements ILogFormatter {
    @Override
    public String format(LogEvent event) {
        if (event == null)
            throw new IllegalArgumentException("Event cannot be null");

        return event.getTimestamp()
                + " | " + event.getLevel()
                + " | " + event.getSource()
                + " | " + event.getMessage();
    }
}
