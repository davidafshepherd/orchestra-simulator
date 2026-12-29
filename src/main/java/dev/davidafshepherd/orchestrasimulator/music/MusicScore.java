package dev.davidafshepherd.orchestrasimulator.music;

/** The part of a composition played by a single instrument. */
public class MusicScore {

  private final Instrument instrument;
  private final int[] notes;
  private final boolean soft;

  /** Marker for keeping the previous note playing. */
  public static final int HOLD = -1;

  /**
   * Creates a music score.
   *
   * @param instrumentName the name of the instrument, such as "Piano".
   * @param notes the MIDI notes to play, where 0 is a rest and {@link #HOLD} keeps the previous note playing.
   * @param soft whether the score should be played softly.
   * @throws IllegalArgumentException if the instrument is not supported.
   */
  public MusicScore(String instrumentName, int[] notes, boolean soft) {
    this.instrument = Instrument.fromName(instrumentName);
    this.notes = notes.clone();
    this.soft = soft;
  }

  /**
   * Returns the MIDI ID of the instrument that plays the score.
   *
   * @return the MIDI ID of the instrument that plays the score.
   */
  public int getInstrumentID() {
    return instrument.getId();
  }

  /**
   * Returns a copy of the MIDI notes in the score.
   *
   * @return the MIDI notes in the score, including any rests and holds.
   */
  public int[] getNotes() {
    return notes.clone();
  }

  /**
   * Returns whether the score should be played softly.
   *
   * @return true if the score should be played softly, or false if loudly.
   */
  public boolean isSoft() {
    return soft;
  }
}
