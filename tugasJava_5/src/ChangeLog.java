import java.time.LocalDateTime;

public class ChangeLog {
    private String action;
    private Student before;
    private Student after;
    private LocalDateTime time;

    public ChangeLog(String action, Student before, Student after) {
        this.action = action;
        this.before = before;
        this.after = after;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return action + " | before=" + before + " | after=" + after + " | time=" + time;
    }
}
