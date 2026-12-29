package dev.davidafshepherd.orchestrasimulator.utils;

import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.music.Instrument;
import dev.davidafshepherd.orchestrasimulator.music.MusicSheet;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Cellist;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Pianist;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Violinist;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** A reader for the musicians or compositions in a configuration file. */
public class ConfigurationReader {

  private final Path file;
  private final List<String> lines;
  private int lineNumber = 0;

  // Matches a musician, such as "Ardyn(Piano)".
  private static final Pattern MUSICIAN_PATTERN = Pattern.compile("([^()]+)\\(([^()]+)\\)");

  // Matches a music score, such as "Piano, soft, {A3, none, F#4}".
  private static final Pattern SCORE_PATTERN = Pattern.compile("(\\w+)\\s*,\\s*(soft|loud)\\s*,\\s*\\{(.*)}");

  /**
   * Creates a reader for a configuration file.
   *
   * @param fileName the path of the file.
   * @throws IOException if the file cannot be read.
   */
  public ConfigurationReader(String fileName) throws IOException {
    file = Path.of(fileName);
    lines = Files.readAllLines(file);
  }

  /**
   * Reads a file of musicians, each in the following format {@code Name(Instrument)}.
   *
   * @param soundSystem the sound system the musicians will play through.
   * @return the musicians, in the order they are listed.
   * @throws ConfigurationException if the file does not follow the expected format.
   */
  public List<Musician> readMusicians(SoundSystem soundSystem) throws ConfigurationException {
    List<Musician> musicians = new ArrayList<>();

    while (hasNextLine()) {
      Matcher matcher = MUSICIAN_PATTERN.matcher(nextLine());
      if (!matcher.matches()) {
        throw formatError("expected a musician in the format 'Name(Instrument)'");
      }

      String name = matcher.group(1).trim();
      String instrumentName = matcher.group(2).trim();

      try {
        musicians.add(
            switch (Instrument.fromName(instrumentName)) {
              case VIOLIN -> new Violinist(name, soundSystem);
              case CELLO -> new Cellist(name, soundSystem);
              case PIANO -> new Pianist(name, soundSystem);
            });
      } catch (IllegalArgumentException e) {
        throw formatError(e);
      }
    }

    return musicians;
  }

  /**
   * Reads a file of compositions, each in the following format:
   *
   * <pre>
   * Name: name
   * Tempo: tempo
   * Length: number of notes
   * Instrument, soft or loud, {note, note, ...}
   * </pre>
   *
   * <p>A note can be followed by its length, such as {@code F#4:2}.
   *
   * @return the compositions, in the order they are listed.
   * @throws ConfigurationException if the file does not follow the expected format.
   */
  public List<Composition> readCompositions() throws ConfigurationException {
    List<Composition> compositions = new ArrayList<>();

    while (hasNextLine()) {
      compositions.add(readComposition());
    }

    if (compositions.isEmpty()) {
      throw new ConfigurationException(file + ": expected at least one composition");
    }

    return compositions;
  }

  /**
   * Reads the next composition and its scores.
   *
   * @return the composition.
   * @throws ConfigurationException if the composition does not follow the expected format.
   */
  private Composition readComposition() throws ConfigurationException {
    String name = readField("Name");
    String tempo = readField("Tempo");
    String length = readField("Length");

    Composition composition;
    try {
      composition = new MusicSheet(name, tempo, Integer.parseInt(length));
    } catch (IllegalArgumentException e) {
      throw formatError(e);
    }

    do {
      readScore(composition);
    } while (hasNextLine() && !peekLine().startsWith("Name"));

    return composition;
  }

  /**
   * Reads the value of a field in the format {@code Field: value}.
   *
   * @param field the name of the field.
   * @return the value of the field.
   * @throws ConfigurationException if the line does not follow the expected format.
   */
  private String readField(String field) throws ConfigurationException {
    String[] parts = nextLine().split(":", 2);
    if (parts.length != 2 || !parts[0].trim().equals(field) || parts[1].isBlank()) {
      throw formatError("expected a line in the format '" + field + ": value'");
    }
    return parts[1].trim();
  }

  /**
   * Reads a score and adds it to a composition.
   *
   * @param composition the composition to add the score to.
   * @throws ConfigurationException if the score does not follow the expected format.
   */
  private void readScore(Composition composition) throws ConfigurationException {
    Matcher matcher = SCORE_PATTERN.matcher(nextLine());
    if (!matcher.matches()) {
      throw formatError("expected a score in the format 'Instrument, soft or loud, {note, note, ...}'");
    }

    String instrumentName = matcher.group(1);
    boolean soft = matcher.group(2).equals("soft");
    List<String> notes = List.of(matcher.group(3).split(",", -1));

    try {
      composition.addScore(instrumentName, notes, soft);
    } catch (IllegalArgumentException e) {
      throw formatError(e);
    }
  }

  /**
   * Skips blank lines and returns whether there is another line to read.
   *
   * @return true if there is another line to read, or false if not.
   */
  private boolean hasNextLine() {
    while (lineNumber < lines.size() && lines.get(lineNumber).isBlank()) {
      lineNumber++;
    }
    return lineNumber < lines.size();
  }

  /**
   * Returns the next line that is not blank and moves past it.
   *
   * @return the next line, without surrounding spaces.
   * @throws ConfigurationException if there are no more lines.
   */
  private String nextLine() throws ConfigurationException {
    if (!hasNextLine()) {
      throw new ConfigurationException(file + ": unexpected end of file");
    }

    String line = peekLine();
    lineNumber++;

    return line;
  }

  /**
   * Returns the next line without moving past it.
   *
   * @return the next line, without surrounding spaces.
   */
  private String peekLine() {
    return lines.get(lineNumber).trim();
  }

  /**
   * Creates an exception that says which line has a problem.
   *
   * @param message the description of the problem.
   * @return the exception.
   */
  private ConfigurationException formatError(String message) {
    return new ConfigurationException(file + ", line " + lineNumber + ": " + message);
  }

  /**
   * Creates an exception that says which line caused another exception.
   *
   * @param cause the exception that was caused by the line.
   * @return the exception.
   */
  private ConfigurationException formatError(IllegalArgumentException cause) {
    return new ConfigurationException(file + ", line " + lineNumber + ": " + cause.getMessage(), cause);
  }
}
