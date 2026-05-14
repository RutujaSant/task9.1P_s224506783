package ontrack;

public class Task {
    private final String taskId;
    private final String studentId;
    private final String feedbackStatus;

    public Task(String taskId, String studentId, String feedbackStatus) {
        this.taskId = taskId;
        this.studentId = studentId;
        this.feedbackStatus = feedbackStatus;
    }

    public String getTaskId() { return taskId; }
    public String getStudentId() { return studentId; }
    public String getFeedbackStatus() { return feedbackStatus; }
}
