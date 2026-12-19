import java.time.LocalDate;
import java.util.*;

public class Test {
    static int checks;
    static void reject(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Ожидался отказ");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
    }
    public static void main(String[] args) {
        var i = new Institute("ИС", "387");
        var d = new Dean(1, "Декан", "d@example.org");
        var f = new Faculty("ФКН", d, List.of(i));
        reject(() -> new University("ВГУ", List.of(f, f)));
        reject(() -> new Faculty("Ф", d, List.of()));
        reject(() -> new Dean(1, "А", "a@example.org"));
        reject(() -> new ResearchAssociate(2, "Б", "b@c", "ИС", Set.of()));
        reject(() -> new Lecturer(2, "Б", "b@c", "ИС", Set.of(i), Set.of()));
        var c = new Course(1, "ИС", 2);
        reject(() -> new Course(1, "Дубль", 3));
        var t = new Lecturer(2, "Б", "b@c", "ИС", Set.of(i), Set.of(c));
        var date = LocalDate.now();
        reject(() -> new Project("А", date, date.minusDays(1)));
        var p = new Project("А", date, date.plusDays(2));
        reject(() -> t.join(p, 0));
        var u = new University("ВГУ", List.of(f));
        reject(() -> u.validate(Set.of(), Set.of(), Set.of()));
        reject(() -> u.validate(Set.of(t), Set.of(c, new Course(2, "К", 1)), Set.of()));
        reject(() -> u.validate(Set.of(t), Set.of(c), Set.of(p)));
        var entry = t.join(p, 10);
        u.validate(Set.of(t), Set.of(c), Set.of(p));
        reject(() -> t.join(p, 5));
        if (Employee.count() != 2 || t.projects().get(0) != entry ||
                entry.researcher != t || entry.project != p || entry.hours != 10)
            throw new AssertionError();
        System.out.println("Проверок пройдено: " + (checks + 1));
    }
}
