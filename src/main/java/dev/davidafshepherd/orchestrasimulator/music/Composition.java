package dev.davidafshepherd.orchestrasimulator.music;

import java.util.List;

/** A piece of music made up of scores for different instruments. */
public interface Composition {

  /**
   * Returns the name of the composition.
   *
   * @return the name of the composition.
   */
  String getName();

  /**
   * Adds a score to the composition.
   *
   * @param instrumentName the name of the instrument, such as "Piano".
   * @param notes the names of the notes, such as "F#4" or "none".
   * @param soft whether the score should be played softly.
   */
  void addScore(String instrumentName, List<String> notes, boolean soft);

  /**
   * Returns the scores in the composition.
   *
   * @return the scores in the composition, in the order they were added.
   */
  MusicScore[] getScores();

  /**
   * Returns the length of the composition.
   *
   * @return the length of the composition.
   */
  int getLength();

  /**
   * Returns the length of a note in milliseconds.
   *
   * @return the length of a note in milliseconds.
   */
  int getNoteLength();
}
