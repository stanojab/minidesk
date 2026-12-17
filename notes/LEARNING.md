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
