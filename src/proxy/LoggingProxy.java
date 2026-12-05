package proxy;

import log.ILogFormatter;
import log.ILogger;
import log.LogEvent;

public class LoggingProxy implements ILogger {
    private ILogger currentLogger;
    private ILogFormatter formatter;

    public LoggingProxy(ILogger currentLogger, ILogFormatter formatter) {
        if (currentLogger == null)
            throw new IllegalArgumentException("currentLogger cannot be null");
        if (formatter == null)
            throw new IllegalArgumentException("formatter cannot be null");

        this.currentLogger = currentLogger;
        this.formatter = formatter;
    }

    public void setLogger(ILogger logger) {
        if (logger == null)
            throw new IllegalArgumentException("currentLogger cannot be null");

        this.currentLogger = logger;
    }


    @Override
    public void log(LogEvent event) {
        //Todo
        System.out.println();
    }

    @Override
    public void setFormatter(ILogFormatter logFormatter) {
        if (logFormatter == null)
            throw new IllegalArgumentException("logFormatter cannot be null");

        this.formatter = logFormatter;
    }
}
