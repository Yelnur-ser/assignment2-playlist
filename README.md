# Assignment 2: Playlist

## 1. What the program does
This program implements the core model of a music application using three Java classes: `Artist`, `Song`, and `Playlist`. `Artist` is an immutable class representing a musician with a name, genre, and debut year. `Song` belongs to one `Artist`, stores its duration, and tracks how many times it has been played and liked (with at most one like allowed per play). `Playlist` manages a fixed-order array of songs without duplicates, allowing songs to be added, removed without leaving gaps, moved up, played together, and reported with total duration and the most played track. The same `Song` object can exist in multiple playlists at the same time while keeping a single shared play/like count.

### UML Class Diagram

```mermaid
classDiagram
    class Artist {
        -final String name
        -final String genre
        -final int debutYear
        +Artist(String name, String genre, int debutYear)
        +getName() String
        +getGenre() String
        +getDebutYear() int
        +isActiveIn(int year) boolean
        +toString() String
    }

    class Song {
        -final String title
        -final Artist artist
        -final int seconds
        -int plays
        -int likes
        +Song(String title, Artist artist, int seconds)
        +getTitle() String
        +getArtist() Artist
        +getSeconds() int
        +getPlays() int
        +getLikes() int
        +play() void
        +like() boolean
        +likeRate() double
        +duration() String
        +toString() String
    }

    class Playlist {
        -final String name
        -final Song[] songs
        -int count
        +Playlist(String name, int capacity)
        +getName() String
        +getCount() int
        +getCapacity() int
        +add(Song s) boolean
        +get(int index) Song
        +remove(int index) Song
        +moveUp(int index) boolean
        +playAll() void
        +totalSeconds() int
        +mostPlayed() Song
        +getSongs() Song[]
        +toString() String
        +printReport() void
    }

    Playlist "0..*" o-- "0..*" Song : aggregation
    Song "0..*" --> "1" Artist : association
```

> If your teacher requires a static image file, save a screenshot/export of this diagram as `docs/classes.png`:
> `![UML Class Diagram](docs/classes.png)`

## 2. How to compile and run
Requires Java 17 or newer. Run the following commands from the repository root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Screenshots
**Main output:**
![Main Output](screenshots/main.png)

**LabTests output (all checks passing):**
![LabTests Output](screenshots/tests.png)

## 3. Design questions & debugging

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**  
`Artist` is completely immutable: all of its fields are `private final`, there are no setters, and `String` and `int` cannot be changed after creation. Returning the `Artist` reference directly is safe because external code cannot modify its state. In contrast, arrays in Java are mutable objects. If `getSongs()` returned the internal `songs` array directly, external code could overwrite elements (for example, `arr[0] = null`), breaking encapsulation and corrupting the playlist's internal state. Returning a new array of length `count` protects the playlist structure while still sharing the same `Song` references.

**Why is the link between `Playlist` and `Song` an aggregation?**  
Aggregation represents a "has-a" relationship where the contained objects have an independent lifecycle. A `Song` can exist without any `Playlist`, can be shared across several playlists at once, and is not destroyed when it is removed from a playlist.

**One bug I met and how I fixed it:**  
In `Song.likeRate()`, dividing `likes / plays` initially used integer division, which returned `0.0` whenever `likes < plays`. I fixed this by casting the numerator to `double`: `(double) likes / plays` (and returning `0.0` when `plays == 0`).

## 4. AI use
AI (Gemini) was used only to generate the UML class diagram based on the assignment specification. No AI-generated Java source code was used, and AI code completion in the IDE was turned off.