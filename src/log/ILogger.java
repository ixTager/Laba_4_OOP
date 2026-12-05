package log;

public interface ILogger {
    void log(LogEvent event);
    void setFormatter(ILogFormatter logFormatter);
}
