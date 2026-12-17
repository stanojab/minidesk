# Progress

Current day: 2 (Java 2: methods, streams, Optional, exceptions)

## Schedule
5 days behind the original plan (Day 1 planned Dec 12, finished Dec 17).
Proposed new plan (to confirm): no Dec 24–26 break, Day 18 buffer dropped, Days 19+20 (TicketTriage walkthrough) merged into one day.
Day 2 Dec 18 → Day 17 Jan 2, Days 19+20 Jan 3, Day 21 Jan 4.

## Log

### Day 1 – 2026-12-17 (planned Dec 12) – unfinished
- **Built:** `java-basics` IntelliJ project; `Movie` record; enums `TicketStatus` and `Priority`; `Ticket` record; `main` with a list of 5 tickets, printing titles, counting OPEN tickets, and finding HIGH + not resolved tickets.
- **Not fixed (skipped by choice):** title/description values swapped in the 5 tickets; `print` instead of `println`, so all output runs together; the open-ticket count is printed inside the loop, so it prints 5 running totals instead of 1 final number. Fix these at the start of Day 2.
- **Understood well:** request → backend → database → response flow; REST URL design (plural nouns, id in the path, filter in the query string); finding method/URL/status in the DevTools Network tab; why the frontend must not access the database (security); creating records and objects.
- **Weak:** JSON syntax (forgot the commas); why GET must be "safe" and that the action goes in the HTTP method (needed the answer); class vs object only as a memorized phrase; why enum beats String (missed "the compiler checks it"); `print` vs `println` and where code goes relative to a loop.
- **Unanswered:** `long` vs `Long` for an id; what `.add()` on `List.of` does (didn't try it); how to "change" a record's status.
- **Quiz:** none.
- **Habit to watch:** asked for the answer on 4 check questions instead of attempting them. These are the interview questions.

## Weak topics to revisit
- JSON syntax (commas, camelCase keys)
- GET is safe/read-only; the action belongs in the HTTP method, not the URL
- `int`/`long` vs `Integer`/`Long` (null, "no id yet")
- `List.of` (immutable) vs `ArrayList`
- Records are immutable: "changing" means creating a new one
- Loop structure: what goes inside vs after a loop
- Explaining class vs object in own words (analogy)
