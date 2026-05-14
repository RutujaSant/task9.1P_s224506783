# User Story: Task Inbox

**As a** student using OnTrack,
**I want** to view a list of all my submitted tasks filtered by my student ID,
**So that** I can quickly track which tasks I have submitted and check their feedback status.

## Acceptance Criteria
1. The system shall return all tasks belonging to a given student ID.
2. The system shall return an empty list when the student has submitted no tasks.
3. The system shall reject invalid (null or empty) student IDs.
4. The system shall allow filtering submitted tasks by feedback status (Pending, Complete, Redo).
5. The system shall return the count of tasks in the inbox for a given student.
