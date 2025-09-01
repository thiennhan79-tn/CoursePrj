package iuh.fit.is;
/**
 * @description:  Class description list of courses
 * @author:  Pham Cao Thien Nhan
 * @version: 1.0
 * @created: 01-Sep-2025
 */
public class Course {
	private String id;
    private String title;
    private int credit;
    private String department;
    public Course() {}
    public Course(String id, String title, int credit, String department) {
        setId(id);
        setTitle(title);
        setCredit(credit);
        setDepartment(department);
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        if (id == null || !id.matches("[a-zA-Z0-9]{3,}")) {
            throw new IllegalArgumentException("ID must have at least 3 characters and contain only letters or digits.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title must not be empty.");
        }
        this.title = title;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        if (credit <= 0) {
            throw new IllegalArgumentException("Credit must be greater than 0.");
        }
        this.credit = credit;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-30s | %-6d | %-20s", id, title, credit, department);
    }

}
