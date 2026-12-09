# Planificator de sesiune

Proiect individual la Șabloane de Proiectare. Aplicația organizează materiile din sesiune sub formă de arbore și arată cât mai este de învățat.

    Semestru -> Materie -> Capitol -> [Sarcină de studiu, Notiță, Link, Imagine]

## Funcționalități

- **add**: adaugă elemente în arbore
- **view**: afișează arborele
- **summary**: timp planificat, făcut și rămas, progres %; pentru o materie, și zilele până la examen cu minutele necesare pe zi

## Tehnologii

Java 17+, Spring Boot 3.4.1, Spring Data JPA, H2, Gradle, HTML și JavaScript.

## Rulare

Din folderul `Proj` (necesită JDK 17+):

    ./gradlew bootRun          # macOS / Linux
    .\gradlew.bat bootRun      # Windows

- Aplicația: http://localhost:8080
- Consola H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:~/h2db/studydb`, user `sa`, fără parolă)

Oprire: `Ctrl + C`.

## REST API

| Metodă | Adresă | Ce face |
|---|---|---|
| POST | `/semesters` | adaugă un semestru |
| POST | `/elements/{id}/children` | adaugă un copil |
| GET | `/semesters` | lista semestrelor |
| GET | `/semesters/{id}` | arborele unui semestru |
| GET | `/elements/{id}/summary` | sumarul unui element |

Tipuri: `SEMESTER`, `SUBJECT`, `CHAPTER`, `TASK`, `NOTE`, `LINK`, `IMAGE`.

Exemplu:

    curl -X POST http://localhost:8080/semesters \
      -H "Content-Type: application/json" \
      -d '{"type":"SEMESTER","title":"Semestrul 1"}'

## Șabloane de proiectare

| Șablon | Unde |
|---|---|
| Composite | `model/` |
| Visitor | `TreeViewVisitor`, `SummaryVisitor` |
| Command | `command/` |
| Adapter | `ElementRepositoryAdapter` |
| Simple Factory | `ElementFactory` |
| Chain of Responsibility | `RequestLoggingFilter` |

## Diagrame

### Arhitectura
![Arhitectura](docs/arhitectura.png)

### Modelul de clase (Composite și Visitor)
![Clase](docs/clase.png)

### Fluxul unei cereri (sumar)
![Secvență](docs/secventa.png)

### Baza de date
![Baza de date](docs/bd.png)

Sursele diagramelor (Mermaid) sunt în folderul `docs/`.

## Structura codului

Pachetul `ro.uvt.planner`: `model`, `controller`, `command`, `visitor`, `persistence`, `dto`, `filter`. Interfața web este în `src/main/resources/static/index.html`.

## Limitări

Nu există încă editare, ștergere, actualizarea progresului sau autentificare.
