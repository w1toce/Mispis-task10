import java.util.*;

public abstract class Employee {
    private static final Set<Integer> codes = new HashSet<>();
    private static int counter;

    public static synchronized int count() {
        return counter;
    }

    protected static int check(int code, String field, Set<Institute> units) {
        if (field == null || field.isBlank() || units == null || units.isEmpty())
            throw new IllegalArgumentException("Нужны специализация и кафедра");
        Set.copyOf(units);
        return code;
    }

    public final int ssNo;
    public final String name;
    public final String email;

    public Employee(int ssNo, String name, String email) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        Objects.requireNonNull(email);
        if (email.isBlank()) throw new IllegalArgumentException("email");
        if (ssNo <= 0 || !email.contains("@"))
            throw new IllegalArgumentException("Проверьте код и почту");
        synchronized (Employee.class) {
            if (!codes.add(ssNo)) throw new IllegalArgumentException("Код уже занят");
            counter++;
        }
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }
}
