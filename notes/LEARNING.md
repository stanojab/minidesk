# What I learned

Reference notes, one section per day, written by Claude during `/done`.
Read these before the meeting with Marko, but be able to say each one **in my own words**.

## Day 1 – How a web app works + Java basics 1

### How a web app works
A web app has three parts. The **frontend** is what the user sees in the browser, the **backend** is a program on a server that holds the rules and does the work, and the **database** stores data permanently. When I search for "blue shoes", the browser sends an **HTTP request** to the backend, the backend asks the database with a **query**, gets the matching rows, turns them into **JSON**, and sends an **HTTP response** back. The frontend then draws the list.
Analogy: dining room (frontend), waiter's order slip (request), kitchen (backend), pantry (database), plate coming back (response).

### Why the frontend never talks to the database directly
Anything running in the browser can be read and changed by the user (F12). So the database password would be exposed, and anyone could read other users' data or delete everything. The backend is where the rules live and where access is checked.

### HTTP
- **Request** = method + URL + headers + optional body.
- **Response** = status code + headers + body.
- Methods: `GET` read, `POST` create, `PUT`/`PATCH` change, `DELETE` remove.
- Status codes: `200` OK, `404` not found, `500` server error.

### JSON
A text format for data that every language understands. `{ }` is an object with `"key": value` pairs separated by **commas**, `[ ]` is a list. Values can be strings, numbers, `true`/`false`, `null`, objects or lists. Keys are usually camelCase (`releaseYear`).

### REST API
An **API** is the menu of things a program lets others ask for. **REST** is a style: URLs name **things** (nouns, plural: `/api/books`, `/api/books/42`), and the **HTTP method** says what to do. Filters go in the query string: `/api/books?author=Tolkien`. Data for `POST`/`PUT` travels in the request **body** as JSON.

### Class, object, record
A **class** is a blueprint; an **object** is one real thing built from it with `new` (cookie cutter vs. cookies). A **record** is a short way to write a class that only carries data: one line gives you fields, constructor, accessors (`title()`), `equals` and a readable `toString`. Records are **immutable**: to "change" one, you create a new one with the new value.

### Enum and List
An **enum** is a type with a fixed set of values (`OPEN, IN_PROGRESS, RESOLVED`). Better than a String because the compiler rejects typos like `"opne"` before the program runs.
A **List** is an ordered collection, indexed from 0. `List.of(...)` can't be changed (`.add()` crashes at runtime with `UnsupportedOperationException`); `new ArrayList<>()` can. `new ArrayList<>(List.of(...))` copies a fixed list into a changeable one.

### Key terms
- **HTTP**: the agreed format for messages between browser and server.
- **Query string**: the `?key=value&key2=value2` part of a URL.
- **Status code**: the number in a response saying how it went.
- **Endpoint**: one method + URL combination the API offers, e.g. `GET /api/books/42`.
- **Immutable**: can't be changed after it's created.
- **Compiler**: the tool that checks Java code and turns it into a runnable program.
- **`int` vs `Integer`** (and `long` vs `Long`): the small-letter version is a plain number and can never be `null`; the capital version is an object and **can** be `null` (useful for "no id yet").

### Likely interview questions
- **Why shouldn't a GET request delete data?** GET must only read. Browsers, crawlers and caches send GETs on their own (preloading, refreshing, indexing), so a deleting GET could wipe data without anyone clicking. Deleting belongs in `DELETE /api/things/7`.
- **What's wrong with `/api/deleteRecipe/7`?** Verb in the URL. In REST the URL is the noun, the HTTP method is the verb.
- **Record or class, when?** Record for plain data that shouldn't change (like data sent in a request or response); class when the object needs changeable state or more behaviour.

## Day 2 – Java 2: methods, streams, Optional, exceptions

### Methods
A **method** is a named block of code that does one job, so you can reuse it instead of copying code.
- **Parameters** = the inputs in the parentheses. **Return type** = what it gives back. `void` = gives nothing back (it just does something, like printing).
- **`return`** sends the result back to the caller. If a method promises `int` but has no `return`, it's a **compile error** ("missing return statement"): the program never starts.
- **`static`** = you can call it from `main` without creating an object first.
- Methods live **inside the class, next to `main`**, not inside `main`.
Analogy: a coffee machine. Inputs go in, you press the button, coffee comes out. You don't care what happens inside.

### `==` vs `.equals()`
`==` asks "is it the **same object**?". `.equals()` asks "does it have the **same content**?". Enums: `==` is fine, because each enum value exists exactly once. Strings: always use `.equals()`.

### Lambda
A **lambda** is a tiny unnamed method written inline: `t -> t.priority() == Priority.HIGH` means "given `t`, return true or false". Left of `->` = input, right = result. `() -> ...` = a lambda with no input.

### Streams
A **stream** processes a list as a chain of steps instead of a hand-written loop.
Analogy: a conveyor belt. Items roll past stations: one throws out the bad ones, one repaints them, and at the end someone packs the result into a box.
- `.stream()`: put the list on the belt.
- `filter(lambda)`: keep only items where the lambda is true.
- `map(lambda)`: turn each item into something else (ticket → its title).
- `toList()`: pack the result into a new list. `count()`: count them (returns **`long`**, not `int`).
- `findFirst()`: take the first item still on the belt. Returns an `Optional`. It takes no arguments; the choosing happens in `filter` before it.
- `collect(...)`: pack the results into something (a list, a map…).
- A stream **never changes the original list**. It builds a new result.
- An unfinished stream (no `toList`/`count`/`findFirst`…) does nothing; printing it shows junk like `ReferencePipeline$3@1b6d…`.

### Map
A **Map** stores **key → value** pairs, and keys are unique. `put(key, value)` stores, `get(key)` looks up. `get` on a missing key returns **`null`**.
Analogy: a coat check. Ticket number (key) → your coat (value).

### Grouping
`collect(Collectors.groupingBy(t -> t.status()))` sorts items into piles by a property and gives a `Map<Status, List<Ticket>>`.
Analogy: a postman sorting letters into pigeonholes by street.

### `null` and NullPointerException
`null` = "there's nothing here". Calling a method on `null` (e.g. `.size()`) crashes with a **`NullPointerException`**, the most common crash in Java.

### Optional
`Optional<T>` = a **box that may or may not contain a value**. A method returning `Optional` honestly says "I might not find anything", and the type forces the caller to check.
Analogy: a parcel locker. Open it: either a package or empty.
- `Optional.of(x)` = box with `x`. `Optional.empty()` = empty box.
- `isPresent()` → true/false. `get()` → take the value out (only after checking! `get()` on an empty box throws `NoSuchElementException`).
- `orElse(backup)` → the value, or `backup` if empty.
- `map(lambda)` → transform the value if there is one, otherwise stay empty.
- `orElseThrow(() -> new SomeException(...))` → the value, or throw that exception.
- Two styles: `if (opt.isPresent()) … opt.get() … else …` or one line `opt.map(t -> t.title()).orElse("not found")`.
- Spring Data's `findById` returns `Optional`, the same pattern used in every backend.

### Exceptions
An **exception** is an object Java creates when something goes wrong. It **stops the normal flow**.
- **`throw`** = raise the alarm (create and throw the exception).
- **`try { }`** = the area being watched. If an alarm goes off inside, the rest of the `try` block is **skipped**.
- **`catch (SomeException e) { }`** = the person who responds and handles it. `e.getMessage()` gives the text.
- Nobody catches it → the program crashes and prints a **stack trace** (error name + message + the list of methods it went through). Read the **first line**.
- **`IllegalArgumentException`** = "you gave me bad input". **`NoSuchElementException`** = "the thing you asked for isn't there".
Analogy: a fire alarm. Someone pulls it (throw), it travels up the floors until someone responsible handles it (catch); if nobody does, the building is evacuated (crash).

### Compact constructor (validating a record)
A record can have a constructor **without a parameter list**. It runs on every `new`, so it's where you check the values:
```java
record Temperature(double celsius) {
    Temperature {
        if (celsius < -273.15) throw new IllegalArgumentException("Below absolute zero");
    }
}
```
Order matters when checking a String: check `== null` **before** calling `isBlank()`, otherwise `isBlank()` on `null` throws a NullPointerException.

### Key terms
- **Parameter**: an input of a method. **Argument**: the actual value you pass in.
- **Return type / `void`**: what a method gives back / nothing.
- **Compile error**: caught before the program runs. **Runtime error (exception)**: happens while it runs.
- **Lambda**: inline unnamed method, `x -> ...`.
- **Stream**: a chain of steps over a collection.
- **Map**: key → value lookup.
- **Optional**: a maybe-empty box.
- **Exception / throw / try / catch / stack trace**: see above.

### Likely interview questions
- **Why `==` for enums but `.equals()` for Strings?** Each enum value exists once, so "same object" = "same value". Two Strings with the same text can be different objects.
- **Loop or stream?** Same result; a stream reads like a list of steps (filter → map → collect) and doesn't change the original list. A simple loop is fine too.
- **Optional vs returning null?** With `null` the caller can forget to check and crash with a NullPointerException. `Optional` makes "maybe nothing" visible in the type.
- **What happens if you call `.get()` on an empty Optional?** `NoSuchElementException`. Use `orElse`, `orElseThrow` or `isPresent` first.
- **Where do you validate input in a record?** In the compact constructor, throwing `IllegalArgumentException`. Then an invalid object can never exist.
- **What does `orElseThrow` have to do with an API?** Later, "not found" becomes an exception that gets turned into an HTTP **404** response.

### Say it to Marko: Optional (my own-words version)
"`Optional` is a box that either holds a value or is empty. I return it from methods that might not find anything, like my `findById`: it filters the tickets by id and `findFirst()` gives back an `Optional<Ticket>`. The caller then has to decide what to do when it's empty, e.g. `.map(t -> t.title()).orElse("not found")` or `orElseThrow(...)` to turn it into an error. With plain `null` you can forget to check and crash with a NullPointerException; with `Optional` the 'might be missing' is visible in the method's return type."
Careful: `Optional` does **not** force handling at compile time. You can still call `.get()` on an empty box and crash at runtime. It makes the risk visible; it doesn't remove it.

### throw / try / catch in one sentence
"`throw` raises the alarm, `try` marks the area being watched, and `catch` is the one who responds and handles it."

## Day 3 – Java 3: interfaces, generics, Maven, unit tests

### Interface
An **interface** is a list of methods a class promises to have: names, inputs and return types, but (usually) no code inside. It says *what* can be done, not *how*.
A class **implements** the interface (`class X implements Y`) and must then write real code for every method, otherwise it's a compile error.
Analogy: a wall socket. Every appliance just needs "a plug that fits"; it doesn't care which power plant is behind the wall. You can swap the power plant without changing the appliances.
```java
interface Notifier {
    void send(String message);          // promise only, no body
}

class EmailNotifier implements Notifier {
    public void send(String message) {  // the real code
        System.out.println("Email: " + message);
    }
}

Notifier n = new EmailNotifier();       // variable type = the interface
n.send("Hi");
```
Why it matters: code that uses `Notifier` doesn't care which class is behind it, so you can swap `EmailNotifier` for `SmsNotifier` (or a fake one in a test) without touching the code that calls `send`. Spring is built around this idea.

### Record vs class
A **record** is a shortcut class for **data that doesn't change**. From `record Book(String title, int pages) {}` Java writes the constructor, the getters (`title()`), `equals` and `toString` for you, and the fields are **final** (can't be changed after creation).
A **class** means you write all of that yourself, and in return you can have fields that **change** over time.
```java
class Book {
    private String title;
    private int pages;

    Book(String title, int pages) {   // constructor: runs on `new Book(...)`
        this.title = title;           // this.title = the field, title = the input
        this.pages = pages;
    }

    String title() { return title; }
    void addPages(int extra) { pages += extra; }   // possible only in a class
}
```
**Constructor:** a special method with the class's name and no return type. It runs once, when you write `new`, and fills in the fields.
**Default values:** a field you never set is `0` / `0.0` / `false` / `null`.
Rule of thumb: use a record when the thing is just a fixed bundle of values (a ticket from the API, a DTO). Use a class when something must change over time or does work (Spring services, controllers, and JPA entities later, which can't be records).

### Generics
**Generics** let you write a class, interface or method once and choose the type later. The `<T>` is a **type parameter**: a placeholder for "some type", filled in when you use it.
You've already used them: `List<Ticket>`, `Optional<Ticket>`, `Map<TicketStatus, List<Ticket>>`.
Analogy: a storage box with a blank label slot. The box is always the same; you write "shoes" or "books" on the label, and from then on only that kind of item goes in.
```java
record Box<T>(T item) {}                // T = "some type, decided later"

Box<String> a = new Box<>("hello");     // T is String here
Box<Integer> b = new Box<>(42);         // T is Integer here
String s = a.item();                    // no cast needed, compiler knows it's a String
Box<String> c = new Box<>(42);          // COMPILE ERROR: 42 is not a String
```
Why it matters: the compiler checks the types for you (a `List<Ticket>` can't accidentally hold a String), and you don't need casts.
- `<>` on the right side (the **diamond**) means "same type as on the left, Java works it out".
- Generics need **object types**, not primitives: `List<Integer>`, never `List<int>`. `Integer` is the **wrapper** class for `int` (it can also be `null`, unlike `int`).
- Common letters: `T` (type), `E` (element), `K`/`V` (key/value), `ID` (an id type, as in Spring's `JpaRepository<Ticket, Long>`).

### Repository (interface + in-memory implementation)
A **repository** is the one place in the app responsible for storing and finding objects (tickets). The rest of the code asks it ("give me ticket 3", "save this ticket") and doesn't care *where* the data lives.
Analogy: a library's front desk. You ask the librarian for a book; whether it's on a shelf, in the basement or in another building is the librarian's problem.
- The **interface** (`TicketRepository`) lists what you can ask for: find all, find by id, save…
- An **implementation** decides where the data actually lives. **In-memory** = in a normal Java `List` in RAM: fast and simple, but everything is gone when the program stops.
- Later (Day 6) a database-backed implementation replaces it, and code that only knows the interface doesn't change.
- A **fake** implementation is also useful in tests: a stand-in that behaves predictably.
```java
interface Clock { int currentHour(); }

class SystemClock implements Clock {          // real: asks the computer
    public int currentHour() { return java.time.LocalTime.now().getHour(); }
}
class FixedClock implements Clock {           // fake: always the same, great for tests
    public int currentHour() { return 9; }
}

static String greeting(Clock clock) {         // only knows the interface
    return clock.currentHour() < 12 ? "Good morning" : "Good afternoon";
}
```
**Field:** a variable that belongs to an object and lives as long as the object (e.g. the list inside an in-memory repository). `private` = only code inside this class can touch it.

### Maven
**Library / dependency:** code someone else wrote that your project uses (e.g. JUnit for tests, Spring for web apps).
**Maven** is a **build tool**: it reads one file, `pom.xml`, then (1) downloads the dependencies listed there, (2) compiles your code, (3) runs the tests, (4) packages everything into a `.jar` file.
Analogy: `pom.xml` is a recipe card with a shopping list. Maven is the kitchen assistant: it buys the ingredients (from **Maven Central**, the big online store of Java libraries), keeps them in your pantry (`~/.m2`, the **local repository**, so each one is downloaded only once) and cooks in a kitchen where everything is always in the same place.
- **pom.xml** = Project Object Model, the description of your project.
- **Coordinates (GAV):** every project and library is identified by `groupId` (who made it, usually a reversed domain: `org.junit.jupiter`), `artifactId` (its name: `junit-jupiter`) and `version`. Like an address: country, street, house number.
- **`<scope>test</scope>`:** this dependency is only available to test code and is not shipped with the app.
- **SNAPSHOT** version (`1.0-SNAPSHOT`) = "still in development, not a final release".
- **Lifecycle commands:** `mvn compile` → `mvn test` → `mvn package`. Each one also runs the ones before it.

### Standard project structure (Maven)
```
my-project/
├── pom.xml
├── src/main/java/       ← app code
├── src/main/resources/  ← config files (later: application.properties)
├── src/test/java/       ← test code, same packages as the code it tests
└── target/              ← Maven's output (compiled classes, jar). Generated, never commit it.
```
**Package:** a named folder for Java classes, declared on the first line: `package com.minidesk;`. The file must sit in the matching folder (`src/main/java/com/minidesk/`). It groups related classes and avoids name clashes, like a postal address for classes. Spring Boot needs your classes in a package.

### Unit test and JUnit
A **unit test** is a small piece of code that runs one piece ("unit") of your code and **checks** the result automatically. Instead of reading printouts in `main` by eye, the test says ✅ or ❌ by itself, and you can rerun all of them in seconds after every change.
Analogy: the checklist a car inspector goes through. Same checks every time, a clear pass/fail, and if a repair broke the brakes, the checklist notices.
**JUnit** is the standard Java library for writing and running tests.
- A test is a method marked `@Test` (an **annotation**: a label that tools read, starting with `@`) in a class under `src/test/java`, in the **same package** as the code it tests.
- Structure every test as **Arrange → Act → Assert**: set things up, do the one thing you're testing, check the result.
- **Assertions:** `assertEquals(expected, actual)`, `assertTrue(...)`, `assertFalse(...)`, `assertThrows(SomeException.class, () -> ...)`. If one fails, the test turns red and tells you what it expected vs what it got.
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;   // static import: use the method without "Assertions."

class PriceCalculatorTest {
    @Test
    void tenPercentOffAHundredIsNinety() {
        PriceCalculator calc = new PriceCalculator();        // Arrange
        double result = calc.withDiscount(100.0, 10);         // Act
        assertEquals(90.0, result);                           // Assert
    }
}
```
- Each test must work **on its own**: create fresh objects inside it, don't rely on another test having run first.
- **Red → green:** write a test that shows a bug (it fails, red), fix the code, rerun (green). Now that bug can never sneak back unnoticed. This kind of test is a **regression test**.
- Test names describe the behaviour: `findByIdReturnsEmptyForUnknownId`, not `test1`.

### Key terms
- **Interface**: a list of methods a class promises to have; says *what*, not *how*.
- **implements / `@Override`**: a class signs the promise / a label that makes the compiler check the method really comes from the interface.
- **Constructor**: special method that runs at `new` and fills the fields.
- **Field**: a variable that belongs to an object; unset fields get default values (`0`, `0.0`, `false`, `null`).
- **Encapsulation**: keeping an object's insides (`private` fields) safe from outside code, e.g. returning `List.copyOf(...)` instead of the real list.
- **Generics / type parameter `<T>`**: write once, choose the type later; the compiler checks it.
- **Wrapper class**: object version of a primitive (`Integer` for `int`), needed inside `< >`.
- **Repository**: the one place that stores and finds objects.
- **In-memory**: kept in a Java list in RAM; gone when the program stops.
- **Maven / pom.xml**: build tool / the file describing the project and its dependencies.
- **Dependency, Maven Central, `~/.m2`**: a library you use / the online store / the local cache.
- **GAV coordinates**: `groupId`, `artifactId`, `version`, the address of a library.
- **Pre-release version**: `-M1` (milestone), `-RC1` (release candidate). Use versions with no suffix.
- **Package**: named folder for classes, declared with `package com.minidesk;`.
- **Unit test / `@Test` / assertion**: automatic check of one piece of code / marks a test method / the check itself.
- **Regression test**: a test written for a bug, so the bug can't come back unnoticed.

### Likely interview questions
- **Why program against an interface?** The code that uses `TicketRepository` doesn't know or care which implementation is behind it, so I can swap the in-memory one for a database one (or a fake in tests) without changing that code. Spring's dependency injection is built on this.
- **Record or class?** Record for a fixed bundle of data (auto constructor, getters, `equals`, `toString`, fields can't change). Class when state must change or the object does work, e.g. a repository holding a list, or a Spring service.
- **What does Maven do?** Reads `pom.xml`, downloads the libraries, compiles, runs the tests and packages a jar, always with the same folder layout (`src/main/java`, `src/test/java`, `target`).
- **What makes a good unit test?** It tests one behaviour, follows Arrange-Act-Assert, creates its own data, has a name that says what should happen, and checks the *content* of the result, not only its size.
- **What should `save` do with an id that already exists?** Replace the old object, not add a duplicate. I found that with a failing test, then fixed it (`removeIf` + `add`).

### Say it to Marko: interface + repository + tests (model answer written by Claude, practise saying it in your own words)
"An interface is a list of methods a class promises to have. It says what can be done, not how. In MiniDesk, `TicketRepository` defines `findAll`, `findById`, `findByStatus` and `save`, and `InMemoryTicketRepository` implements them with an `ArrayList`. The rest of the code only uses the interface, so later I can swap in a database version without changing it. I proved it works with JUnit tests, and one of them caught a real bug: saving a ticket with an existing id created a duplicate, so I made the test fail first and then fixed `save` to replace the old ticket."
