package dev.davidafshepherd.orchestrasimulator.people.musicians;

import dev.davidafshepherd.orchestrasimulator.music.Instrument;
import dev.davidafshepherd.orchestrasimulator.music.MusicScore;
import dev.davidafshepherd.orchestrasimulator.people.Person;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** A musician who plays the piano. */
public class Pianist extends Person implements Musician {

  private final int instrumentID = Instrument.PIANO.getId();
  private final SoundSystem soundSystem;
  private int seat;
  private int loudness;
  private final List<Integer> notes = new ArrayList<>();
  private Iterator<Integer> nextNote = notes.iterator();

  /**
   * Creates a pianist without a seat.
   *
   * @param name the name of the pianist.
   * @param soundSystem the sound system the pianist plays through.
   */
  public Pianist(String name, SoundSystem soundSystem) {
    super(name);
    this.soundSystem = soundSystem;
  }

  /**
   * Creates a pianist sitting in the given seat.
   *
   * @param name the name of the pianist.
   * @param soundSystem the sound system the pianist plays through.
   * @param seat the seat number, between 0 and 15.
   */
  public Pianist(String name, SoundSystem soundSystem, int seat) {
    this(name, soundSystem);
    setSeat(seat);
  }

  @Override
  public int getInstrumentID() {
    return instrumentID;
  }

  @Override
  public void setSeat(int seat) {
    this.seat = seat;
    soundSystem.setInstrument(seat, instrumentID);
  }

  @Override
  public void readScore(int[] notes, boolean soft) {
    this.notes.clear();

    for (int note : notes) {
      this.notes.add(note);
    }

    nextNote = this.notes.iterator();
    loudness = soft ? Instrument.PIANO.getSoftVolume() : Instrument.PIANO.getLoudVolume();
  }

  @Override
  public void playNextNote() {
    if (nextNote.hasNext()) {
      int note = nextNote.next();
      if (note != MusicScore.HOLD) {
        soundSystem.playNote(seat, note, loudness);
      }
    }
  }
}
