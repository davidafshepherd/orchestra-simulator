package dev.davidafshepherd.orchestrasimulator.music;

/** The supported instruments, with their MIDI ID, name and playing volumes. */
public enum Instrument {
  VIOLIN(41, "Violin", 50, 100),
  CELLO(43, "Cello", 50, 100),
  PIANO(1, "Piano", 75, 150);

  private final int id;
  private final String name;
  private final int softVolume;
  private final int loudVolume;

  /**
   * Creates an instrument.
   *
   * @param id the MIDI ID of the instrument.
   * @param name the name of the instrument, such as "Piano".
   * @param softVolume the volume for playing softly.
   * @param loudVolume the volume for playing loudly.
   */
  Instrument(int id, String name, int softVolume, int loudVolume) {
    this.id = id;
    this.name = name;
    this.softVolume = softVolume;
    this.loudVolume = loudVolume;
  }

  /**
   * Returns the instrument with the given name.
   *
   * @param name the name of the instrument.
   * @return the instrument with the given name.
   * @throws IllegalArgumentException if the instrument is not supported.
   */
  public static Instrument fromName(String name) {
    for (Instrument instrument : values()) {
      if (instrument.name.equals(name)) {
        return instrument;
      }
    }
    throw new IllegalArgumentException("Unknown instrument '" + name + "'");
  }

  /**
   * Returns the MIDI ID of the instrument.
   *
   * @return the MIDI ID of the instrument.
   */
  public int getId() {
    return id;
  }

  /**
   * Returns the volume for playing softly.
   *
   * @return the volume for playing softly.
   */
  public int getSoftVolume() {
    return softVolume;
  }

  /**
   * Returns the volume for playing loudly.
   *
   * @return the volume for playing loudly.
   */
  public int getLoudVolume() {
    return loudVolume;
  }
}
