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
