from pathlib import Path
# Class name, superclass, attributes and constructor body
model = {
'University': ('','String name,List<Faculty> faculties', '''
        if (faculties.isEmpty()) throw new IllegalArgumentException("Нужен факультет");
        faculties = List.copyOf(faculties);
        var deans = new HashSet<Dean>();
        var units = new HashSet<Institute>();
        for (Faculty f : faculties) {
            if (!deans.add(f.dean)) throw new IllegalArgumentException("Декан уже назначен");
            for (Institute i : f.institutes)
                if (!units.add(i)) throw new IllegalArgumentException("Кафедра уже назначена");
        }'''),
'Faculty': ('','String name,Dean dean,List<Institute> institutes','''
        if (institutes.isEmpty()) throw new IllegalArgumentException("Нужна кафедра");
        institutes = List.copyOf(institutes);'''),
'Institute': ('','String name,String address',''),
'Employee': ('','int ssNo,String name,String email','''
        if (ssNo <= 0 || !email.contains("@"))
            throw new IllegalArgumentException("Проверьте код и почту");
        synchronized (Employee.class) {
            if (!codes.add(ssNo)) throw new IllegalArgumentException("Код уже занят");
            counter++;
        }'''),
'AdministrativeEmployee': ('Employee','',''),
'Dean': ('AdministrativeEmployee','',''),
'ResearchAssociate': ('Employee','String fieldOfStudy,Set<Institute> institutes',''),
'Lecturer': ('ResearchAssociate','Set<Course> courses',''),
'Course': ('','int id,String name,float hours','''
        if (id <= 0 || !Float.isFinite(hours) || hours <= 0)
            throw new IllegalArgumentException("Неверный ID или часы");
        if (!ids.add(id)) throw new IllegalArgumentException("ID курса уже занят");'''),
'Project': ('','String name,LocalDate start,LocalDate end','''
        if (end.isBefore(start)) throw new IllegalArgumentException("Проверьте даты");'''),
'Participation': ('','ResearchAssociate researcher,Project project,int hours','''
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");''')
}
extras = {
'University': '''    public void validate(Set<ResearchAssociate> staff, Set<Course> courses,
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

''',
'Employee': '''    private static final Set<Integer> codes = new HashSet<>();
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

''',
'Lecturer': '''    private static int checkCourses(int code, Set<Course> courses) {
        if (courses == null || courses.isEmpty())
            throw new IllegalArgumentException("Нужен курс");
        Set.copyOf(courses);
        return code;
    }

''',
'Course': '''    private static final Set<Integer> ids = Collections.synchronizedSet(new HashSet<>());

''',
'ResearchAssociate': '''    private final Map<Project, Participation> work = new LinkedHashMap<>();

    public Participation join(Project project, int hours) {
        if (work.containsKey(project)) throw new IllegalArgumentException("Уже участвует");
        var entry = new Participation(this, project, hours);
        work.put(project, entry);
        return entry;
    }

    public List<Participation> projects() {
        return List.copyOf(work.values());
    }

'''
}
args={}
for name,(parent,fields,body) in model.items():
    own=fields.split(',') if fields else []
    inherited=args.get(parent,[])
    args[name]=inherited+own
    code='import java.util.*;\n'+('import java.time.LocalDate;\n' if name=='Project' else '')
    code+='\npublic '+('abstract ' if name=='Employee' else '')+'class '+name
    code+=(' extends '+parent if parent else '')+' {\n'+extras.get(name,'')
    for f in own: code+='    public final '+f+';\n'
    pars=', '.join(args[name])
    if len(pars)>58: pars=pars.replace(', ',',\n            ',2)
    code+='\n    '+('' if name=='Participation' else 'public ')+name+'('+pars+') {\n'
    if parent:
        vals=[x.split()[-1] for x in inherited]
        if name=='ResearchAssociate': vals[0]='check(ssNo, fieldOfStudy, institutes)'
        if name=='Lecturer': vals[0]='checkCourses(ssNo, courses)'
        code+='        super('+', '.join(vals)+');\n'
    for f in own:
        t,v=f.split()
        if t not in ('int','float'):
            code+=f'        Objects.requireNonNull({v});\n'
        if t=='String':
            code+=f'        if ({v}.isBlank()) throw new IllegalArgumentException("{v}");\n'
    if body: code+=body.strip('\n')+'\n'
    for f in own:
        t,v=f.split()
        val=f'Set.copyOf({v})' if t.startswith('Set') else v
        code+=f'        this.{v} = {val};\n'
    Path('src',name+'.java').write_text(code+'    }\n}\n',encoding='utf8')
