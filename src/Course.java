import java.util.*;

public class Course {
    private static final Set<Integer> ids = Collections.synchronizedSet(new HashSet<>());

    public final int id;
    public final String name;
    public final float hours;

    public Course(int id, String name, float hours) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        if (id <= 0 || !Float.isFinite(hours) || hours <= 0)
            throw new IllegalArgumentException("Неверный ID или часы");
        if (!ids.add(id)) throw new IllegalArgumentException("ID курса уже занят");
        this.id = id;
        this.name = name;
        this.hours = hours;
    }
}
