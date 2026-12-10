package log.impl.logger;

import log.ILogger;
import log.ILogFormatter;
import log.LogEvent;

public class NullLogger implements ILogger {

    @Override
    public void log(LogEvent event) {}

    @Override
    public void setFormatter(ILogFormatter logFormatter) {}
}
