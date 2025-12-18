import java.util.*;

class Course {
    private String name;
    private String day;
    private String time;

    public Course(String name, String day, String time) {
        this.name = name;
        this.day = day;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getDay() {
        return day;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return name + " - " + day + " at " + time;
    }
}

public class CourseTimetable {
    private static List<Course> timetable = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // Add a course
    private static void addCourse() {
        System.out.print("Enter course name: ");
        String name = sc.nextLine();
        System.out.print("Enter day: ");
        String day = sc.nextLine();
        System.out.print("Enter time (e.g., 10:00AM): ");
        String time = sc.nextLine();

        timetable.add(new Course(name, day, time));
        System.out.println("✅ Course added successfully!\n");
    }

    // Detect class
    private static void detectClass() {
        System.out.print("Enter day: ");
        String day = sc.nextLine();
        System.out.print("Enter time (e.g., 10:00AM): ");
        String time = sc.nextLine();

        boolean found = false;
        for (Course c : timetable) {
            if (c.getDay().equalsIgnoreCase(day) && c.getTime().equalsIgnoreCase(time)) {
                System.out.println("📘 Class found: " + c.getName() + " at " + c.getTime() + " on " + c.getDay());
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No class scheduled at " + time + " on " + day);
        }
        System.out.println();
    }

    // Display timetable
    private static void displayTimetable() {
        if (timetable.isEmpty()) {
            System.out.println("⚠ Timetable is empty.\n");
            return;
        }
        System.out.println("📅 Course Timetable:");
        for (Course c : timetable) {
            System.out.println(" - " + c);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("===== Course Timetable Menu =====");
            System.out.println("1. Add Course");
            System.out.println("2. Detect Class");
            System.out.println("3. Display Timetable");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addCourse(); break;
                case 2: detectClass(); break;
                case 3: displayTimetable(); break;
                case 4: System.out.println("👋 Exiting..."); return;
                default: System.out.println("⚠ Invalid choice!\n");
            }
        }
    }
}