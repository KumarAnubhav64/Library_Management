package upms.model;

public class Project {
    private int id;
    private String title;
    private String description;
    private String deadline;
    private int supervisorId;
    private int studentId;
    private String status;

    public Project(int id, String title, String description, String deadline, int supervisorId, int studentId, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.supervisorId = supervisorId;
        this.studentId = studentId;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDeadline() { return deadline; }
    public int getSupervisorId() { return supervisorId; }
    public int getStudentId() { return studentId; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public void setSupervisorId(int supervisorId) { this.supervisorId = supervisorId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setStatus(String status) { this.status = status; }
}
