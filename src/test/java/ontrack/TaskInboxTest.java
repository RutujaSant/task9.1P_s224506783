package ontrack;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class TaskInboxTest {

    private TaskInbox inbox;

    @Before
    public void setUp() {
        inbox = new TaskInbox();
    }

    @Test
    public void testAddTaskAndRetrieveForStudent() {
        Task t = new Task("T001", "s224506783", "Pending");
        inbox.addTask(t);
        List<Task> tasks = inbox.getTasksForStudent("s224506783");
        assertEquals(1, tasks.size());
        assertEquals("T001", tasks.get(0).getTaskId());
    }

    @Test
    public void testEmptyInboxReturnsEmptyList() {
        List<Task> tasks = inbox.getTasksForStudent("s999999999");
        assertTrue(tasks.isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullStudentIdThrowsException() {
        inbox.getTasksForStudent(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyStudentIdThrowsException() {
        inbox.getTasksForStudent("");
    }

    @Test
    public void testFilterByFeedbackStatus() {
        inbox.addTask(new Task("T001", "s224506783", "Pending"));
        inbox.addTask(new Task("T002", "s224506783", "Complete"));
        inbox.addTask(new Task("T003", "s224506783", "Pending"));
        List<Task> pending = inbox.getTasksByStatus("s224506783", "Pending");
        assertEquals(2, pending.size());
    }

    @Test
    public void testTaskCountForStudent() {
        inbox.addTask(new Task("T001", "s224506783", "Pending"));
        inbox.addTask(new Task("T002", "s224506783", "Complete"));
        assertEquals(99, inbox.getTaskCount("s224506783"));
    }
}