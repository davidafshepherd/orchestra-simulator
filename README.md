# Orchestra Simulator

A simulator that recreates the sound of an orchestra performing a given composition.

## Getting Started

To build the project, run:

```bash
mvn package
```

To run the simulator, run:

```bash
java -jar target/orchestra-simulator-1.0-SNAPSHOT.jar <musicians_file> <compositions_file> <years>
```

The simulator loads musicians and compositions from the specified files and simulates the specified number of years. A year is one round of the simulation, in which the simulator chooses 3 compositions at random, invites the musicians needed to play them and performs them using a MIDI synthesizer. If there are insufficient musicians for a composition, the remaining scores are not played. Each musician has a 50% chance of leaving the orchestra after each year.

To run the tests, run:

```bash
mvn test
```

This project requires **Java 17 or later** and **Maven 3.6.3 or later**.

## Configuration Files

The musicians file contains one musician per line, who plays the `Piano`, `Violin` or `Cello`:

```text
Ardyn(Piano)
Gilgamesh(Violin)
Bahamut(Cello)
```

The compositions file contains one or more compositions, each with one or more scores:

```text
Name: Never gonna give you up
Tempo: Allegro
Length: 10
Piano, soft, {A3, B3, D4, B3, F#4, none, F#4, none, E4, none}
Violin, loud, {A3, B3, D4, B3, F#4, none, F#4, none, E4, none}
```

| Field | Description |
|---|---|
| `Name` | The name of the composition. |
| `Tempo` | `Larghissimo`, `Lento`, `Andante`, `Moderato`, `Allegro` or `Presto`. |
| `Length` | The number of notes in each score, where a longer note counts as several. |
| Score | An instrument, `soft` or `loud`, and its notes (where `none` is a rest). |

To make a note longer, add its length after a colon. For example, `F#4:3` plays `F#4` for the length of 3 notes.

## Project Structure

- [src/main/java](src/main/java/dev/davidafshepherd/orchestrasimulator) contains the Orchestra Simulator implementation:
  - [App.java](src/main/java/dev/davidafshepherd/orchestrasimulator/App.java) contains the entry point of the application.
  - [music](src/main/java/dev/davidafshepherd/orchestrasimulator/music) defines the instruments, music scores and compositions.
  - [people](src/main/java/dev/davidafshepherd/orchestrasimulator/people) defines the musicians and the conductor.
  - [orchestra](src/main/java/dev/davidafshepherd/orchestrasimulator/orchestra) defines how the musicians play together.
  - [OrchestraSimulator.java](src/main/java/dev/davidafshepherd/orchestrasimulator/OrchestraSimulator.java) simulates the orchestra.
  - [utils](src/main/java/dev/davidafshepherd/orchestrasimulator/utils) defines a sound system and a configuration file reader.
- [src/main/resources](src/main/resources) contains the sample configuration files:
  - [musicians.txt](src/main/resources/musicians.txt) contains 18 musicians.
  - [compositions-long.txt](src/main/resources/compositions-long.txt) contains 4 compositions.
  - [compositions-short.txt](src/main/resources/compositions-short.txt) contains the shortened version of the same 4 compositions.
  - [songs](src/main/resources/songs) contains 51 files, each of which contains a single composition.
- [src/test/java](src/test/java/dev/davidafshepherd/orchestrasimulator) contains the unit tests.

## Preview

https://github.com/user-attachments/assets/6d71dbe1-eeda-44ab-8390-fc3a2053c9ce

https://github.com/user-attachments/assets/c90623b7-2c56-454b-aed6-9663d9105f32

https://github.com/user-attachments/assets/d2096181-9bde-4c01-9ad5-a0888cd7dabc
