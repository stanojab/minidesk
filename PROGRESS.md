# Progress

Current day: 5 (REST CRUD, service layer, DTOs, status codes, ResponseEntity)

## Schedule
**Confirmed plan (Dec 23). It replaces the dates in the CLAUDE.md curriculum.** Stanoja works Dec 25 – Jan 4, about 4–5 hours a day (Dec 28 and Jan 2: 5–6), on a laptop. Days 1–4 finished Dec 17–21.

| Date | Course day | Goal by the evening |
|---|---|---|
| Dec 25 | 5 | CRUD for tickets, service layer, DTOs, status codes |
| Dec 26 | 6 | SQL basics, Docker, tickets stored in PostgreSQL |
| Dec 27 | 7 + 8 | Flyway, notes per ticket, validation, clean 400/404 errors |
| Dec 28 | 9 + 10 + CI | Main tests (Mockito, MockMvc), GitHub Actions CI (~45 min), `/api/stats`, N+1 demo (~30 min). **Backend done** |
| Dec 29 | 11 | TypeScript and Angular basics, static ticket list |
| Dec 30 | 12 + 13 | Real tickets from the API, routing, detail page with notes |
| Dec 31 | 14 | Forms: create ticket, add note, resolve. **Frontend done** |
| Jan 1 | 15 | AI triage with Spring AI |
| Jan 2 | 16 + 17 | RAG demo, then Docker for the whole app (1–2 h), cloud explained (~20 min) |
| Jan 3 | 19 + 20 | TicketTriage walkthrough, one small feature |
| Jan 4 | 21 | Mock interview, 3-minute demo |

- **Testcontainers:** explain only, don't build (Dec 28).
- **Day 18 (review/buffer) dropped.** Instead: 5 quick questions on older topics in the end-of-day block, about 10 minutes.
- **From Dec 27:** 15 minutes a day reading the TicketTriage part that matches the day's topic.
- **If behind on Dec 28:** finish the tests first, move CI to Jan 2, skip the stats, start Angular anyway.
- **If behind on Dec 31:** drop styling and extra forms, start AI anyway.
- **Never cut:** Days 15, 16, 19–21. If Jan 4 isn't possible, do the mock interview on the evening of Jan 3 and skip the small feature.

## Log

### Day 4 – 2026-12-21 (planned Dec 15)
- **Built (new Spring Boot 4.2.1 project `backend`, package `com.minidesk.backend`):** generated with Initializr (Spring Web), pom cleaned up; `HelloController` with `GET /api/hello` (text) and `GET /api/hello/info` (`AppInfo` record as JSON); package `ticket` with the Day 3 classes; `InMemoryTicketRepository` as a bean; `TicketController` with constructor injection, `GET /api/tickets`; temporary `DemoTickets` bean that saves 3 tickets at startup. Claude checked `/api/tickets`: 200 + JSON with 3 tickets.
- **Understood well:** controller mappings (both hello endpoints right the first time); reading `Content-Type` in DevTools; wrote the constructor injection and `DemoTickets` without help; ran the generated test with `mvnw`. Asked strong questions: which `findAll` runs with two implementations, why the interface has no `@Component`, how to have two repository objects.
- **Weak:** returned the repository itself instead of `findAll()` (needed hints 1 and 2); mixed up "interface" and "implementation"; what an interface variable gains you (said "idk" at the start); which object Spring puts in the field and why both classes share it (explained several ways); explaining dependency injection.
- **Not shown:** the startup error with the unlabelled repository (step 4 of the chunk 3 task).
- **End-of-day explanation:** not attempted, they asked Claude to answer it. Claude's model answer is in LEARNING.md, clearly marked.
- **Small leftovers:** `Ticket` is not `public`; `@Component` could be `@Repository` on the repository; Day 3's repository tests not copied into `backend`; `application.properties` not explained yet.
- **Quiz:** none.
- **Habit to watch:** third day in a row without explaining the main concept themselves. Start Day 5 with one spoken sentence about DI, and keep it small.

### Day 3 – 2026-12-18/20 (planned Dec 14)
- **Built (in `java-basics`):** `Shape` interface + `Square`/`Circle` (first as classes with no constructor → area always `0.0`, then records), `List<Shape>` loop; generic records `Tagged<T>` and `Pair<A, B>`; `TicketRepository` interface + `InMemoryTicketRepository`.
- **Built (new Maven project `java-maven`, package `com.minidesk`):** generated with IntelliJ, JUnit Jupiter 6.1.3 with `test` scope; ticket classes + repository moved in; `InMemoryTicketRepository` with an `ArrayList` field, `findAll` returning `List.copyOf`, `findByStatus` returning a list, `save` that replaces an existing id (`removeIf` + `add`); `InMemoryTicketRepositoryTest` with 5 green tests, incl. `assertThrows` + message check and a regression test for duplicate ids (red first, then green).
- **Understood well:** missing interface method = compile error; records can implement interfaces; using generics (`Tagged<Shape>` + `.item().area()` after hint 1); reading the NullPointerException message to find the null field; `removeIf` fix from pseudocode (hint 3); `assertThrows` incl. the message, on their own; `orElseThrow()` in a test; red → green workflow.
- **Weak:** statements (a `for` loop) placed outside `main`, directly in the class; field default values (`side` = 0.0, list = `null` → NPE); picked a pre-release version (`6.2.0-M1`); copied files without `package` lines; forgot `@Test` twice; test names describe the situation, not the expected result; `findByStatus` test checks only the size (shown `allMatch` / compare ids, not yet added); `Main.Shape` nested interface.
- **Unanswered:** why a missing method is a *compile* error (who catches it, when); what to add to class `Square` so `new Square(5)` works (a constructor).
- **Skipped:** the end-of-day "explain it to Marko" answer. They asked Claude to answer it; Claude's model answer is in LEARNING.md, clearly marked. `mvn test` via the Maven panel not confirmed (no surefire report in `target/`; tests only run with IntelliJ's green arrow).
- **Quiz:** none.
- **Rules changed (Dec 18, at their request):** mostly coding, at most one question per concept, interview questions only at the end of the day (CLAUDE.md rules 5, 7, 10 + tutor style). Claude's slip: the generics example `Box<T>` was also step 1 of the task. They spotted it, and the task was changed to `Tagged<T>`.
- **Habit to watch:** with mid-lesson questions gone, the end-of-day explanation is the only speaking practice left, and it was skipped today. Day 2's was pasted. Explaining out loud is the #1 skill for Jan 5; don't skip it on Day 4.

### Day 2 – 2026-12-17/18 (planned Dec 13)
- **Built (in `java-basics`):** `countByStatus` (loop, returns `int`) and `countByStatus2` (stream + `count()`, returns `long`); `printTitles` (void); stream filter for HIGH + not RESOLVED; `groupingBy` status into a `Map`; `findById` returning `Optional<Ticket>` via `filter` + `findFirst`; handling it with `isPresent`/`get` and with `map`/`orElse`; try/catch around creating a ticket with a blank title (`IllegalArgumentException`). Compact constructor not shown to Claude.
- **Shown by Claude, not yet retyped:** `findByIdOrThrow` with `orElseThrow(() -> new NoSuchElementException(...))`.
- **Skipped by choice:** the Day 1 fixes (swapped title/description, so "titles" print as work/home/personal). Running without try/catch to read a stack trace.
- **Understood well:** where methods go and what `return` does; stream `filter`/`toList`/`count`; a stream doesn't change the original list; `groupingBy` + `Map.get` returning `null`; `count()` returns `long` (fixed by changing the return type); Optional `map`/`orElse` after one hint; `==` on enums.
- **Weak:** explaining in own words. The "explain Optional to Marko" answer was pasted from an outside source (it contained a wrong claim, "compile time"), and they couldn't say how they used Optional in their own `findById`. They mixed up `throw` and `try` ("try rings the alarm"). `findFirst` needed hint 1 (thought it takes an argument). Tried `.stream()` on an Optional. "I don't know" on "missing return" → it's a compile error.
- **Unanswered:** what `nickname("Bob")` returns; order of `title == null` vs `isBlank()`; why `orElseThrow` takes `() -> new ...`; what `.get()` on an empty Optional does (Claude answered: `NoSuchElementException`).
- **Quiz:** none.
- **Habit to watch:** still skipping check questions (5+ today) and wanting to rush to the next step. Pasting a polished answer instead of saying it in own words: Marko will ask follow-ups that a pasted answer can't survive.
- **Note:** rule 1 ("never edit my code") was removed from CLAUDE.md on Dec 17.

### Day 1 – 2026-12-17 (planned Dec 12) – unfinished
- **Built:** `java-basics` IntelliJ project; `Movie` record; enums `TicketStatus` and `Priority`; `Ticket` record; `main` with a list of 5 tickets, printing titles, counting OPEN tickets, and finding HIGH + not resolved tickets.
- **Not fixed (skipped by choice, again on Day 2):** title/description values swapped in the 5 tickets; `print` instead of `println`; the open-ticket count printed inside the loop (made obsolete by `countByStatus` on Day 2).
- **Understood well:** request → backend → database → response flow; REST URL design (plural nouns, id in the path, filter in the query string); finding method/URL/status in the DevTools Network tab; why the frontend must not access the database (security); creating records and objects.
- **Weak:** JSON syntax (forgot the commas); why GET must be "safe" and that the action goes in the HTTP method (needed the answer); class vs object only as a memorized phrase; why enum beats String (missed "the compiler checks it"); `print` vs `println` and where code goes relative to a loop.
- **Unanswered:** `long` vs `Long` for an id; what `.add()` on `List.of` does (didn't try it); how to "change" a record's status (answered by Claude on Day 2: create a new record).
- **Quiz:** none.
- **Habit to watch:** asked for the answer on 4 check questions instead of attempting them. These are the interview questions.

## Weak topics to revisit
- **Explaining in own words** (Optional, class vs object, interface + repository, dependency injection): say it, don't paste it or have Claude answer it. Skipped on Days 3 and 4.
- **Dependency injection:** what it is, where MiniDesk uses it, why not `new` (separate empty list, tied to one class), one shared object per bean
- Return the data, not the object that looks after it (`findAll()`, not the repository)
- Request flow through the backend: Tomcat → controller → repository → Jackson → JSON
- Code that runs goes **inside a method**; a class body holds only fields, methods, nested types
- Field default values (`0`, `0.0`, `null`) → initialise fields, or NPE; constructors (`new Square(5)`)
- Record vs class: when to use which
- Interface vs implementation, and why the variable type is the interface (still mixed up on Day 4)
- Maven: GAV, `test` scope, no `-M`/`-RC` versions, `package` line must match the folder, run `mvn test` not only the green arrow
- JUnit: `@Test` on every test, names that say the expected result, assert the content (`allMatch`, ids), not just the size
- `throw` vs `try` vs `catch` (who raises, what's watched, who handles)
- Optional: how `findById` uses it; `.get()` on empty → `NoSuchElementException`; `orElseThrow(() -> ...)` and why it's a lambda
- `findFirst()` takes no argument; the choosing happens in `filter`
- Compile error vs runtime exception (missing return vs NullPointerException)
- Check `null` before `isBlank()`
- JSON syntax (commas, camelCase keys)
- GET is safe/read-only; the action belongs in the HTTP method, not the URL
- `int`/`long` vs `Integer`/`Long` (null, "no id yet")
- `List.of` (immutable) vs `ArrayList`
- Records are immutable: "changing" means creating a new one
- Explaining class vs object in own words (analogy)
