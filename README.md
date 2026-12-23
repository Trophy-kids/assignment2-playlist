# Assignment 2: Playlist

Music app core in Java using encapsulation and object relationships (`Artist`, `Song`, `Playlist`), with a console demo (`Main`) and self-checks (`LabTests`).

![Class diagram](docs/classes.png)

## Compile and Run

From the project root (`assignment2-playlist`):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests

Screenshots:

screenshots/main.png (or your screenshot filename in screenshots/)

screenshots/tests.png (or your screenshot filename in screenshots/)

Notes in My Own Words
Why getArtist() can return the object itself while getSongs() must return a new array: Artist is immutable (final fields, no setters), so callers cannot corrupt its internal state. getSongs() exposes the internal backing array, so returning a new copy prevents external code from mutating the playlist's array or leaving gaps/nulls.

Why Playlist and Song is aggregation: A song exists independently of any playlist and can belong to multiple playlists at the same time; destroying a playlist does not destroy the song.

Bug I hit and fixed: In LabTests, the like() assertion expected false after only one like on a song with two plays (likes < plays), so I updated the test to verify both a second valid like() and the subsequent rejected like().

AI Use
Tool: Gemini (AI code completion in IntelliJ IDEA disabled).

Used for: Clarifying requirements, class structure, test assertions, and README draft.

Code parts: Assisted with drafts and checks for Artist, Song, Playlist, Main, and LabTests; all code was compiled, run, and verified manually.