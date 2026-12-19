import java.util.*;
import java.time.LocalDate;

public class Project {
    public final String name;
    public final LocalDate start;
    public final LocalDate end;

    public Project(String name, LocalDate start, LocalDate end) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);
        if (end.isBefore(start)) throw new IllegalArgumentException("Проверьте даты");
        this.name = name;
        this.start = start;
        this.end = end;
    }
}
