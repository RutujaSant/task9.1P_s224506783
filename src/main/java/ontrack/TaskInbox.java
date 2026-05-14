package ontrack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskInbox {
    private final List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        tasks.add(task);
    }

    public List<Task> getTasksForStudent(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        }
        return tasks.stream()
            .filter(t -> t.getStudentId().equals(studentId))
            .collect(Collectors.toList());
    }

    public List<Task> getTasksByStatus(String studentId, String status) {
        return getTasksForStudent(studentId).stream()
            .filter(t -> t.getFeedbackStatus().equalsIgnoreCase(status))
            .collect(Collectors.toList());
    }

    public int getTaskCount(String studentId) {
        return getTasksForStudent(studentId).size();
    }
}
