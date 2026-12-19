import java.util.*;

public class ResearchAssociate extends Employee {
    private final Map<Project, Participation> work = new LinkedHashMap<>();

    public Participation join(Project project, int hours) {
        if (work.containsKey(project)) throw new IllegalArgumentException("Уже участвует");
        var entry = new Participation(this, project, hours);
        work.put(project, entry);
        return entry;
    }

    public List<Participation> projects() {
        return List.copyOf(work.values());
    }

    public final String fieldOfStudy;
    public final Set<Institute> institutes;

    public ResearchAssociate(int ssNo,
            String name,
            String email, String fieldOfStudy, Set<Institute> institutes) {
        super(check(ssNo, fieldOfStudy, institutes), name, email);
        Objects.requireNonNull(fieldOfStudy);
        if (fieldOfStudy.isBlank()) throw new IllegalArgumentException("fieldOfStudy");
        Objects.requireNonNull(institutes);
        this.fieldOfStudy = fieldOfStudy;
        this.institutes = Set.copyOf(institutes);
    }
}
