package dev.davidafshepherd.orchestrasimulator.people.conductors;

import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.music.MusicScore;
import dev.davidafshepherd.orchestrasimulator.orchestra.Orchestra;
import dev.davidafshepherd.orchestrasimulator.people.Person;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;
import java.util.LinkedHashSet;
import java.util.Set;

/** A person who manages an orchestra of musicians and directs them in playing compositions. */
public class Conductor extends Person {

  private final SoundSystem soundSystem;
  private final Set<Musician> musicians = new LinkedHashSet<>();
  private final Orchestra orchestra = new Orchestra();

  /**
   * Creates a conductor with no musicians in their orchestra.
   *
   * @param name the name of the conductor.
   * @param soundSystem the sound system the orchestra plays through.
   */
  public Conductor(String name, SoundSystem soundSystem) {
    super(name);
    this.soundSystem = soundSystem;
  }

  /**
   * Adds a musician to the orchestra.
   *
   * @param musician the musician to add.
   */
  public void registerMusician(Musician musician) {
    musicians.add(musician);
  }

  /**
   * Removes a musician from the orchestra.
   *
   * @param musician the musician to remove.
   */
  public void unregisterMusician(Musician musician) {
    musicians.remove(musician);
  }

  /**
   * Returns a copy of the musicians in the orchestra.
   *
   * @return the musicians in the orchestra, in the order they joined.
   */
  public Set<Musician> getRegisteredMusicians() {
    return new LinkedHashSet<>(musicians);
  }

  /**
   * Plays a composition from start to finish.
   *
   * @param composition the composition to play.
   */
  public void playComposition(Composition composition) {
    assignScores(composition.getScores());
    playNotes(composition.getLength(), composition.getNoteLength());
    soundSystem.init();
    musicians.forEach(musician -> orchestra.standUp(musician));
  }

  /**
   * Seats one musician per score and hands them the score.
   *
   * @param scores the scores to assign.
   */
  private void assignScores(MusicScore[] scores) {
    int unassignedScores = 0;

    for (MusicScore score : scores) {
      Musician musician = findAvailableMusician(score.getInstrumentID());
      if (musician != null && orchestra.sitDown(musician) == Orchestra.SEATED) {
        musician.readScore(score.getNotes(), score.isSoft());
      } else {
        unassignedScores++;
      }
    }

    if (0 < unassignedScores) {
      System.out.printf("%d of %d scores will not be played as there are not enough musicians or seats.%n", unassignedScores, scores.length);
    }
  }

  /**
   * Returns a musician who plays the given instrument and is not seated yet.
   *
   * @param instrumentID the MIDI ID of the instrument.
   * @return the musician, or null if there is none.
   */
  private Musician findAvailableMusician(int instrumentID) {
    for (Musician musician : musicians) {
      if (musician.getInstrumentID() == instrumentID && !orchestra.isSeated(musician)) {
        return musician;
      }
    }
    return null;
  }

  /**
   * Plays the seated musicians' notes one at a time.
   *
   * @param noteCount the number of notes to play.
   * @param noteLength the length of each note in milliseconds.
   */
  private void playNotes(int noteCount, int noteLength) {
    try {
      for (int i = 0; i < noteCount; i++) {
        orchestra.playNextNote();
        Thread.sleep(noteLength);
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
