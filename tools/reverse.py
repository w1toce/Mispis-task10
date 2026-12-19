from pathlib import Path
import subprocess,re
names=sorted(p.stem for p in Path("src").glob("*.java"))
raw=subprocess.check_output(["javap","-p","-classpath","build",*names],text=True)
lines=['@startuml','hide circle','skinparam classAttributeIconSize 0','skinparam shadowing false','skinparam monochrome true\nskinparam dpi 240\nskinparam backgroundColor white\nskinparam defaultFontColor black\nskinparam classBackgroundColor white\nskinparam classBorderColor black','skinparam nodesep 25','skinparam ranksep 40']
links=[]
for line in raw.splitlines():
    s=re.sub(r'java\.(lang|util|time)\.','',line.strip())
    if not s or s.startswith('Compiled'): continue
    if 'class ' in s:
        cls=s.split('class ')[1].split()[0]
        if ' extends ' in s: links.append(cls+' --|> '+s.split(' extends ')[1].split()[0])
        lines.append(s.replace('public ','').split(' extends ')[0].rstrip(' {')+' {')
    elif s=='}': lines.append(s)
    elif not s.startswith('static {}'):
        s=s.replace('public ','+').replace('private ','-').replace('protected ','#').replace('static ','{static} ')
        if s[0] not in '+-#': s='~'+s
        lines.append(s.rstrip(';'))
lines+=links+['''
University "1" *-- "1..*" Faculty
Faculty "1" *-- "1..*" Institute
Dean "1" -- "0..1" Faculty : leads
ResearchAssociate "1..*" --o "1..*" Institute
Lecturer "1..*" -- "1..*" Course
ResearchAssociate "1" -- "0..*" Participation
Participation "1..*" -- "1" Project
Main ..> University
Main ..> Lecturer
@enduml''']
Path('uml/classes.puml').write_text('\n'.join(lines),encoding='utf8')

