import java.util.*;

public class Faculty {
    public final String name;
    public final Dean dean;
    public final List<Institute> institutes;

    public Faculty(String name, Dean dean, List<Institute> institutes) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        Objects.requireNonNull(dean);
        Objects.requireNonNull(institutes);
        if (institutes.isEmpty()) throw new IllegalArgumentException("Нужна кафедра");
        institutes = List.copyOf(institutes);
        this.name = name;
        this.dean = dean;
        this.institutes = institutes;
    }
}
