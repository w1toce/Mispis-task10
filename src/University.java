import java.util.*;

public class University {
    public void validate(Set<ResearchAssociate> staff, Set<Course> courses,
            Set<Project> projects) {
        var units = new HashSet<Institute>();
        for (Faculty f : faculties) units.addAll(f.institutes);
        var assigned = new HashSet<Institute>();
        var taught = new HashSet<Course>();
        var active = new HashSet<Project>();
        for (var member : staff) {
            assigned.addAll(member.institutes);
            if (member instanceof Lecturer teacher) taught.addAll(teacher.courses);
            for (var entry : member.projects()) active.add(entry.project);
        }
        if (!assigned.equals(units)) throw new IllegalArgumentException("Кафедры");
        if (!taught.equals(courses)) throw new IllegalArgumentException("Курсы");
        if (!active.equals(projects)) throw new IllegalArgumentException("Проекты");
    }

    public final String name;
    public final List<Faculty> faculties;

    public University(String name, List<Faculty> faculties) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        Objects.requireNonNull(faculties);
        if (faculties.isEmpty()) throw new IllegalArgumentException("Нужен факультет");
        faculties = List.copyOf(faculties);
        var deans = new HashSet<Dean>();
        var units = new HashSet<Institute>();
        for (Faculty f : faculties) {
            if (!deans.add(f.dean)) throw new IllegalArgumentException("Декан уже назначен");
            for (Institute i : f.institutes)
                if (!units.add(i)) throw new IllegalArgumentException("Кафедра уже назначена");
        }
        this.name = name;
        this.faculties = faculties;
    }
}
