import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0 || !args[0].equals("--project")) {
            Institute toizi = new Institute("ТОиЗИ", "297");
            Institute is = new Institute("ИС", "387");
            Institute ct = new Institute("ЦТ", "311п");
            Institute itu = new Institute("ИТУ", "312п");
            Institute piit = new Institute("ПиИТ", "380");
            Dean head = new Dean(101, "Ирина Орлова", "dean@example.org");
            Faculty fkn = new Faculty("ФКН", head, List.of(toizi, is, ct, itu, piit));
            University vgu = new University("ВГУ", List.of(fkn));
            var staff = List.of(
                    new ResearchAssociate(102, "Соломатин Дмитрий Иванович",
                            "ds@example.org", "Защита информации", Set.of(piit, toizi)),
                    new ResearchAssociate(103, "Чекмарёв Андрей Игоревич",
                            "ac@example.org", "Моделирование систем", Set.of(piit, is)),
                    new ResearchAssociate(104, "Нужных Алексей Васильевич",
                            "an@example.org", "Интеллектуальные системы", Set.of(piit, ct, itu)));
            vgu.validate(Set.copyOf(staff), Set.of(), Set.of());
            System.out.println("Кафедры на факультете " + fkn.name + ": \n");
            for (Institute i : fkn.institutes) System.out.println(i.name);
            System.out.println("\n");
            System.out.println("Сотрудники кафедры " + piit.name + ": \n");
            for (var member : staff)
                if (member.institutes.contains(piit)) System.out.println(member.name);
            return;
        }
        Scanner input = new Scanner(System.in);
        Institute unit = new Institute("ПиИТ", "ауд. 380");
        Dean dean = new Dean(101, "Ирина Орлова", "dean@example.org");
        Faculty faculty = new Faculty("ФКН", dean, List.of(unit));
        University university = new University("ВГУ", List.of(faculty));
        Course course = new Course(10, "Проектирование ИС", 4);
        Lecturer teacher = new Lecturer(102, "Олег Смирнов", "os@example.org",
                "Моделирование", Set.of(unit), Set.of(course));
        System.out.println(university.name + " / " + faculty.name + " / " + unit.name);
        System.out.println("Декан: " + dean.name + ". Сотрудников: " + Employee.count());
        System.out.println(teacher.name + " ведёт курс «" + course.name + "»");
        System.out.println("Введите название проекта:");
        if (!input.hasNextLine()) return;
        String name = input.nextLine().trim();
        if (name.isBlank()) {
            System.out.println("Пустое название проекта");
            return;
        }
        Project project = new Project(name, LocalDate.of(2026, 9, 1),
                LocalDate.of(2026, 12, 31));
        System.out.println("Введите часы участия:");
        while (input.hasNextLine()) {
            try {
                int hours = Integer.parseInt(input.nextLine().trim());
                Participation p = teacher.join(project, hours);
                university.validate(Set.of(teacher), Set.of(course), Set.of(project));
                System.out.printf("%s | %s | %d ч.%n", p.researcher.name,
                        p.project.name, p.hours);
                return;
            } catch (IllegalArgumentException ex) {
                System.out.println("Введите целое положительное число:");
            }
        }
    }
}
