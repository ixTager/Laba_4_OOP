package proxy;

import log.ILogFormatter;
import log.ILogger;
import log.LogEvent;

import java.util.Objects;

public class LoggingProxy implements ILogger {

    private final ILogger target;

    public LoggingProxy(ILogger target) {
        this.target = Objects.requireNonNull(
                target,
                "Target logger cannot be null"
        );
    }

    @Override
    public void log(LogEvent event) {
        target.log(event);
    }

    @Override
    public void setFormatter(ILogFormatter formatter) {
        target.setFormatter(formatter);
    }
}
