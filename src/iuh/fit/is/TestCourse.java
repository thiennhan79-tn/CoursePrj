package iuh.fit.is;
/**
 * @description:  Class description list of courses
 * @author:  Pham Cao Thien Nhan
 * @version: 1.0
 * @created: 01-Sep-2025
 */

import java.util.Scanner;

public class TestCourse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList cl = new CourseList(5);
        
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add course");
            System.out.println("2. Show all courses");
            System.out.println("3. Remove course");
            System.out.println("4. Search course by ID");
            System.out.println("5. Search course by title");
            System.out.println("6. Search course by department");
            System.out.println("7. Sort courses by title");
            System.out.println("8. Find course(s) with max credit");
            System.out.println("9. Find department with most courses");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Credit: ");
                        int credit = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        cl.addCourse(new Course(id, title, credit, dept));
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.printf("%-10s %-20s %-6s %-15s%n", "ID", "Title", "Credit", "Department");
                    for (Course c : cl.getCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to remove: ");
                    String rid = sc.nextLine();
                    cl.removeCourse(rid);
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    String sid = sc.nextLine();
                    Course found = cl.searchCourseById(sid);
                    System.out.println(found != null ? found : "Not found");
                    break;
                case 5:
                    System.out.print("Enter title keyword: ");
                    String t = sc.nextLine();
                    for (Course c : cl.searchCourse(t)) {
                        System.out.println(c);
                    }
                    break;
                case 6:
                    System.out.print("Enter department: ");
                    String d = sc.nextLine();
                    for (Course c : cl.searchCourseByDepartment(d)) {
                        System.out.println(c);
                    }
                    break;
                case 7:
                    for (Course c : cl.sortCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 8:
                    for (Course c : cl.findMaxCreditCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 9:
                    System.out.println("Department with most courses: " + cl.findDepartmentWithMostCourses());
                    break;
                case 0:
                    System.out.println("Bye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

}