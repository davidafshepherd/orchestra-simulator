package dev.davidafshepherd.orchestrasimulator.orchestra;

import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import java.util.HashMap;

/** A group of seated musicians who play together. */
public class Orchestra {

  private static final int SEAT_COUNT = 16;

  /** Returned by {@link #sitDown} when the musician was given a seat. */
  public static final int SEATED = 0;

  /** Returned by {@link #sitDown} when every seat is taken. */
  public static final int NO_FREE_SEATS = 1;

  /** Returned by {@link #sitDown} when the musician already has a seat. */
  public static final int ALREADY_SEATED = 2;

  private final HashMap<Integer, Musician> seating;

  /** Creates an orchestra with no seated musicians. */
  public Orchestra() {
    seating = new HashMap<>();
  }

  /**
   * Gives a musician the first free seat.
   *
   * @param musician the musician to seat.
   * @return {@link #SEATED}, {@link #NO_FREE_SEATS} or {@link #ALREADY_SEATED}.
   */
  public int sitDown(Musician musician) {
    if (isSeated(musician)) {
      return ALREADY_SEATED;
    }

    for (int seat = 0; seat < SEAT_COUNT; seat++) {
      if (!seating.containsKey(seat)) {
        seating.put(seat, musician);
        musician.setSeat(seat);
        return SEATED;
      }
    }

    return NO_FREE_SEATS;
  }

  /**
   * Returns whether a musician is seated.
   *
   * @param musician the musician to look for.
   * @return true if the musician is seated, or false if not.
   */
  public boolean isSeated(Musician musician) {
    return seating.containsValue(musician);
  }

  /**
   * Frees a musician's seat, or does nothing if they are not seated.
   *
   * @param musician the musician to stand up.
   */
  public void standUp(Musician musician) {
    seating.values().remove(musician);
  }

  /** Makes every seated musician play the next note of their score. */
  public void playNextNote() {
    for (Musician musician : seating.values()) {
      musician.playNextNote();
    }
  }
}
