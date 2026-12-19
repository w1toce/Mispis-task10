import java.util.*;

public class Lecturer extends ResearchAssociate {
    private static int checkCourses(int code, Set<Course> courses) {
        if (courses == null || courses.isEmpty())
            throw new IllegalArgumentException("Нужен курс");
        Set.copyOf(courses);
        return code;
    }

    public final Set<Course> courses;

    public Lecturer(int ssNo,
            String name,
            String email, String fieldOfStudy, Set<Institute> institutes, Set<Course> courses) {
        super(checkCourses(ssNo, courses), name, email, fieldOfStudy, institutes);
        Objects.requireNonNull(courses);
        this.courses = Set.copyOf(courses);
    }
}
