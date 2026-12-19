import java.util.*;

public class Participation {
    public final ResearchAssociate researcher;
    public final Project project;
    public final int hours;

    Participation(ResearchAssociate researcher, Project project, int hours) {
        Objects.requireNonNull(researcher);
        Objects.requireNonNull(project);
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        this.researcher = researcher;
        this.project = project;
        this.hours = hours;
    }
}
