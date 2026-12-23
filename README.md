# Assignment 2 — Music Playlist System

**Author:** Amina Yergalikyzy  
**Language:** Java 17+

## 1. Project Description

This project implements a music playlist management system using
object-oriented programming in Java. It allows users to create artists,
songs and playlists, track plays and likes, and manage songs within
playlists. The program uses arrays to store songs and validates incorrect
inputs to prevent runtime errors. It demonstrates encapsulation,
association, aggregation and defensive copying.

## 2. Class Diagram

![UML Class Diagram](classes.png)

## 3. Project Structure

- `Artist.java` — stores artist information.
- `Song.java` — stores song information, duration, plays and likes.
- `Playlist.java` — manages songs using an array.
- `Main.java` — demonstrates the functionality of the system.
- `LabTests.java` — checks the correctness of the implementation.
- `classes.png` — UML class diagram.

## 4. Compilation and Execution

Java 17 or newer is required.

Compile the program from the project root:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

## 5. Screenshots

### Main Program

![Main Program Output](docs/screenshots/main1.png)
![Main Program Output](docs/screenshots/main2.png)

### Lab Tests

![Lab Tests Output](docs/screenshots/tests.png)
![Lab Tests Output](docs/screenshots/tests1.png)

## 6. Object-Oriented Programming Concepts

### Encapsulation

All instance fields are private. Public methods provide controlled
access to the data and prevent invalid modifications.

### Association

The Song class has an association with the Artist class.
Each song references one artist, while one artist can be associated
with multiple songs.

### Aggregation

The Playlist class aggregates Song objects. Songs can exist independently
of playlists, and the same Song object can belong to multiple playlists.
Therefore, removing a song from one playlist does not delete the song
from another playlist.

### Method Overriding

The Artist, Song and Playlist classes override the toString() method
to provide readable descriptions of their objects.

## 7. Difference Between getArtist() and getSongs()

The getArtist() method returns the original Artist object.
This is safe because Artist is immutable: its fields are private
and final, and it has no setter methods.

The getSongs() method returns a new array containing references
to the existing Song objects. Changing an element in the returned
array does not change the internal playlist array.

However, the Song objects themselves are shared, so changing their
plays or likes affects the same objects in the original playlist.

## 8. Testing

The LabTests class includes 32 checks covering:

- Normal operations.
- Boundary values.
- Invalid inputs.
- Playlist capacity restrictions.
- Adding, removing and moving songs.
- Finding the most played song.
- Defensive copying.
- Empty playlists.

## 9. Reflection

One of the difficulties I encountered was implementing the remove()
method. Initially, I shifted the array elements in the wrong direction
and returned the removed song before completing the loop.

I corrected this by saving the original song in a temporary variable,
shifting the remaining elements one position to the left, clearing the
last occupied cell and decreasing the song count.

This assignment helped me improve my understanding of arrays,
object references, variable scope, encapsulation and aggregation.

## 10. AI Usage Disclosure

ChatGPT was mainly used as a learning assistant to provide guidance,
identify mistakes in my implementation, explain Java concepts and help
with Git commits and GitHub commands.

I implemented the core Artist, Song and Playlist classes through practice and corrected mistakes based on feedback.

I reviewed the provided explanations and code to understand how
the implementation works.