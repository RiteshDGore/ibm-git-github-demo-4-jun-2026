# IBM EMS API — Git & GitHub Hands-On Lab (Starter Project)

This is the **starter project** for the Employee Management System (EMS) used
in the Git & GitHub hands-on lab. It is a working Java 17 / Spring Boot 3
Maven project with four feature modules, each split into four layers.

> **This project exists to give your team real files to practice Git and
> GitHub on.** The actual coding is intentionally small — a few `TODO (Lab)`
> comments per file. The real assignment is the workflow: fork, branch,
> commit, push, pull request, review, merge, resolve conflicts, and sync.
> Follow the companion guide **`git-github-hands-on-lab.md`** for the full
> set of exercises.

---

## Project structure

```
ibm-ems-api/
├── pom.xml
├── README.md                     ← you are here
├── .gitignore
├── changelogs/
│   ├── employee-CHANGELOG.md     ← shared file for Team Employee (all 4 members edit)
│   ├── department-CHANGELOG.md   ← shared file for Team Department
│   ├── project-CHANGELOG.md      ← shared file for Team Project
│   └── job-CHANGELOG.md          ← shared file for Team Job
└── src/main/
    ├── resources/application.properties
    └── java/com/ibm/training/ems/
        ├── EmsApplication.java
        ├── employee/
        │   ├── model/Employee.java
        │   ├── repository/EmployeeRepository.java
        │   ├── service/EmployeeService.java
        │   └── controller/EmployeeController.java
        ├── department/   (same 4-layer structure)
        ├── project/       (same 4-layer structure)
        └── job/            (same 4-layer structure)
```

## Team ownership map

| Team | Package | Members (4) |
|------|---------|--------------|
| Team Employee | `employee/` | Model Engineer · Repository Engineer · Service Engineer · Controller Engineer |
| Team Department | `department/` | Model Engineer · Repository Engineer · Service Engineer · Controller Engineer |
| Team Project | `project/` | Model Engineer · Repository Engineer · Service Engineer · Controller Engineer |
| Team Job | `job/` | Model Engineer · Repository Engineer · Service Engineer · Controller Engineer |

Each team owns exactly **one package**. Within a team, each member owns
exactly **one file** (`model`, `repository`, `service`, or `controller`).
That mapping is what keeps the git history readable — you should always be
able to tell who touched what, and why, from `git log`.

## Running the project locally

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`. Try:

```bash
curl http://localhost:8080/api/employees
curl http://localhost:8080/api/departments
curl http://localhost:8080/api/projects
curl http://localhost:8080/api/jobs
```

H2 console (browser-based DB viewer): `http://localhost:8080/h2-console`
— JDBC URL: `jdbc:h2:mem:emsdb`, username `sa`, empty password.

## Where to start

Go to **`git-github-hands-on-lab.md`** and follow the exercises in order.
Do not skip ahead to writing code before Exercise 1 (Fork & Clone) — the
whole point of this lab is the workflow, not the feature.
