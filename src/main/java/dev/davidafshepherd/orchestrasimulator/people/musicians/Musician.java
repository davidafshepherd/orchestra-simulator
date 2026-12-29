package dev.davidafshepherd.orchestrasimulator.people.musicians;

/** Someone who can sit in an orchestra and play a score on their instrument. */
public interface Musician {

  /**
   * Returns the name of the musician.
   *
   * @return the name of the musician.
   */
  String getName();

  /**
   * Returns the MIDI ID of the instrument the musician plays.
   *
   * @return the MIDI ID of the instrument the musician plays.
   */
  int getInstrumentID();

  /**
   * Assigns the musician a seat.
   *
   * @param seat the seat number, between 0 and 15.
   */
  void setSeat(int seat);

  /**
   * Replaces the musician's current score.
   *
   * @param notes the MIDI notes to play.
   * @param soft whether to play the notes softly rather than loudly.
   */
  void readScore(int[] notes, boolean soft);

  /** Plays the next note of the current score, or does nothing if none are left. */
  void playNextNote();
}
