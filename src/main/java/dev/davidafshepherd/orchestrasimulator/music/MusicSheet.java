package dev.davidafshepherd.orchestrasimulator.music;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** A composition written with note names and a tempo marking. */
public class MusicSheet implements Composition {

  private final String name;
  private final int length;
  private final int noteLength;
  private final List<MusicScore> scores = new ArrayList<>();

  private static final String REST = "none";
  private static final int REST_MIDI_NOTE = 0;
  private static final int MAX_MIDI_NOTE = 127;
  private static final int NOTES_PER_OCTAVE = 12;

  // Matches a letter, an optional accidental and an octave, such as "F#4".
  private static final Pattern NOTE_PATTERN = Pattern.compile("([A-G])([#b]?)([0-9])");

  // The length of a note in milliseconds for each tempo marking.
  private static final Map<String, Integer> NOTE_LENGTHS =
      Map.of(
          "Larghissimo", 500,
          "Lento", 350,
          "Andante", 250,
          "Moderato", 175,
          "Allegro", 125,
          "Presto", 75);

  /**
   * Creates a music sheet without any scores.
   *
   * @param name the name of the composition.
   * @param tempo the tempo marking, such as "Allegro".
   * @param length the length of the composition.
   * @throws IllegalArgumentException if the tempo is not supported or the length is not positive.
   */
  public MusicSheet(String name, String tempo, int length) {
    if (!NOTE_LENGTHS.containsKey(tempo)) {
      throw new IllegalArgumentException("Unknown tempo '" + tempo + "'");
    }

    if (length <= 0) {
      throw new IllegalArgumentException("Length must be positive, but was " + length);
    }

    this.name = name;
    this.length = length;
    this.noteLength = NOTE_LENGTHS.get(tempo);
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public void addScore(String instrumentName, List<String> notes, boolean soft) {
    List<Integer> midiNotes = new ArrayList<>();

    for (String note : notes) {
      // Split the note from its optional length.
      String[] parts = note.split(":", 2);
      midiNotes.add(toMidiNote(parts[0]));

      // Hold the note for the rest of its length.
      int noteLength = parts.length == 2 ? parseNoteLength(parts[1].trim()) : 1;
      midiNotes.addAll(Collections.nCopies(noteLength - 1, MusicScore.HOLD));
    }

    // Validate the score's length.
    if (midiNotes.size() != length) {
      throw new IllegalArgumentException("Expected a length of " + length + " notes, but found " + midiNotes.size());
    }

    scores.add(new MusicScore(instrumentName, midiNotes.stream().mapToInt(midiNote -> midiNote).toArray(), soft));
  }

  @Override
  public MusicScore[] getScores() {
    return scores.toArray(new MusicScore[0]);
  }

  @Override
  public int getLength() {
    return length;
  }

  @Override
  public int getNoteLength() {
    return noteLength;
  }

  /**
   * Converts a note name to its corresponding MIDI note number, such as "C4" to 60.
   *
   * @param noteName the name of the note, such as "F#4" or "none" for a rest.
   * @return the MIDI note number, such as 66 or 0 for a rest.
   * @throws IllegalArgumentException if the note is not supported.
   */
  private static int toMidiNote(String noteName) {
    String trimmedName = noteName.trim();
    if (trimmedName.equals(REST)) {
      return REST_MIDI_NOTE;
    }

    Matcher matcher = NOTE_PATTERN.matcher(trimmedName);
    if (!matcher.matches()) {
      throw new IllegalArgumentException("Unknown note '" + trimmedName + "'");
    }

    int accidental =
        switch (matcher.group(2)) {
          case "#" -> 1;
          case "b" -> -1;
          default -> 0;
        };

    int octaveStart = (Integer.parseInt(matcher.group(3)) + 1) * NOTES_PER_OCTAVE;
    int midiNote = octaveStart + semitonesAboveC(matcher.group(1)) + accidental;

    if (MAX_MIDI_NOTE < midiNote) {
      throw new IllegalArgumentException("Note '" + trimmedName + "' is too high");
    }

    return midiNote;
  }

  /**
   * Returns how many semitones a note letter is above C.
   *
   * @param letter the letter of the note, from "A" to "G".
   * @return the number of semitones above C.
   * @throws IllegalArgumentException if the letter is not a note.
   */
  private static int semitonesAboveC(String letter) {
    return switch (letter) {
      case "C" -> 0;
      case "D" -> 2;
      case "E" -> 4;
      case "F" -> 5;
      case "G" -> 7;
      case "A" -> 9;
      case "B" -> 11;
      default -> throw new IllegalArgumentException("Unknown note letter '" + letter + "'");
    };
  }

  /**
   * Parses the length of a note.
   *
   * @param value the text to parse.
   * @return the length of the note.
   * @throws IllegalArgumentException if the value is not a positive whole number.
   */
  private static int parseNoteLength(String value) {
    int noteLength;

    try {
      noteLength = Integer.parseInt(value);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Note length must be a whole number, but was '" + value + "'");
    }

    if (noteLength < 1) {
      throw new IllegalArgumentException("Note length must be a positive number, but was '" + value + "'");
    }

    return noteLength;
  }
}
