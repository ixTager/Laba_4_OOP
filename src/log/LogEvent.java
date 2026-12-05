package log;

import java.security.Timestamp;
import java.util.logging.Level;

public class LogEvent {
    private Timestamp timestamp;
    private Level level;
    private String source;
    private String message;
}
