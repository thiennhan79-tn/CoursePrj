package iuh.fit.is;

/**
 * @description:  Class description list of courses
 * @author:  Pham Cao Thien Nhan
 * @version: 1.0
 * @created: 01-Sep-2025
 */
import java.util.Arrays;

public class CourseList {
	private int count = 0;
    private Course[] courses;

    public CourseList(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0.");
        }
        courses = new Course[n];
    }

    public boolean addCourse(Course c) {
        if (exists(c)) {
            System.out.println("Course already exists!");
            return false;
        }
        if (count == courses.length) {
            courses = Arrays.copyOf(courses, courses.length * 2); 
        }
        courses[count++] = c;
        return true;
    }

    public boolean exists(Course c) {
        return searchCourseById(c.getId()) != null;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        System.out.println("Course not found!");
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCourse(String title) {
        return Arrays.stream(courses, 0, count)
                .filter(c -> c.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toArray(Course[]::new);
    }

    public Course[] searchCourseByDepartment(String dept) {
        return Arrays.stream(courses, 0, count)
                .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
                .toArray(Course[]::new);
    }

    public Course[] sortCourses() {
        Course[] copy = Arrays.copyOf(courses, count);
        Arrays.sort(copy, (c1, c2) -> c1.getTitle().compareToIgnoreCase(c2.getTitle()));
        return copy;
    }

    public Course[] findMaxCreditCourses() {
        int max = Arrays.stream(courses, 0, count).mapToInt(Course::getCredit).max().orElse(-1);
        return Arrays.stream(courses, 0, count)
                .filter(c -> c.getCredit() == max)
                .toArray(Course[]::new);
    }

    public String findDepartmentWithMostCourses() {
        return Arrays.stream(courses, 0, count)
                .map(Course::getDepartment)
                .distinct()
                .max((d1, d2) -> Long.compare(
                        Arrays.stream(courses, 0, count).filter(c -> c.getDepartment().equalsIgnoreCase(d1)).count(),
                        Arrays.stream(courses, 0, count).filter(c -> c.getDepartment().equalsIgnoreCase(d2)).count()
                ))
                .orElse(null);
    }

}