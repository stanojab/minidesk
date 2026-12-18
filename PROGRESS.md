# Progress

Current day: 3 (Java 3: interfaces, generics basics, Maven, project structure, unit tests, first JUnit test)

## Schedule
5 days behind the original plan (Day 1 planned Dec 12, finished Dec 17; Day 2 finished Dec 18).
Proposed new plan (still to confirm): no Dec 24–26 break, Day 18 buffer dropped, Days 19+20 (TicketTriage walkthrough) merged into one day.
Day 2 Dec 18 → Day 17 Jan 2, Days 19+20 Jan 3, Day 21 Jan 4. Day 2 finished on this plan's date.

## Log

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
- **Explaining in own words** (Optional, class vs object): say it, don't paste it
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
