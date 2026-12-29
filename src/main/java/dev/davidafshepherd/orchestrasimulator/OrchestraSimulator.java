package dev.davidafshepherd.orchestrasimulator;

import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.music.MusicScore;
import dev.davidafshepherd.orchestrasimulator.people.conductors.Conductor;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/** A simulator of an orchestra. */
public class OrchestraSimulator {

  private static final String CONDUCTOR_NAME = "Carlos Kleiber";
  private static final int COMPOSITIONS_PER_YEAR = 3;

  private final List<Musician> musicians;
  private final List<Composition> compositions;
  private final Conductor conductor;
  private final Random random = new Random();

  // The pause after each composition in milliseconds.
  private static final int PAUSE_LENGTH = 3000;

  /**
   * Creates an orchestra simulator whose orchestra has no musicians yet.
   *
   * @param soundSystem the sound system used to play the music.
   * @param musicians all the musicians who can be invited to the orchestra.
   * @param compositions all the compositions that can be performed.
   */
  public OrchestraSimulator(SoundSystem soundSystem, List<Musician> musicians, List<Composition> compositions) {
    this.musicians = musicians;
    this.compositions = compositions;
    this.conductor = new Conductor(CONDUCTOR_NAME, soundSystem);
  }

  /** Chooses and performs a year's compositions. */
  public void performForAYear() {
    List<Composition> chosenCompositions = chooseCompositions();
    inviteMusicians(chosenCompositions);
    performCompositions(chosenCompositions);
    removeMusicians();
  }

  /**
   * Chooses the compositions to perform in a year at random.
   *
   * <p>The same composition can be chosen more than once.
   *
   * @return the chosen compositions, in the order they will be performed.
   */
  private List<Composition> chooseCompositions() {
    List<Composition> chosenCompositions = new ArrayList<>();

    for (int i = 0; i < COMPOSITIONS_PER_YEAR; i++) {
      chosenCompositions.add(compositions.get(random.nextInt(compositions.size())));
    }

    String names = chosenCompositions.stream().map(composition -> composition.getName()).collect(Collectors.joining(", "));
    System.out.println("Chosen compositions: " + names);

    return chosenCompositions;
  }

  /**
   * Invites as many new musicians as the orchestra needs to play the given compositions.
   *
   * @param chosenCompositions the compositions to be performed.
   */
  private void inviteMusicians(List<Composition> chosenCompositions) {
    Map<Integer, Integer> vacancies = countRequiredMusicians(chosenCompositions);
    Set<Musician> orchestra = conductor.getRegisteredMusicians();

    for (Musician musician : orchestra) {
      vacancies.merge(musician.getInstrumentID(), -1, (currCount, decrement) -> currCount + decrement);
    }

    for (Musician musician : musicians) {
      int instrumentID = musician.getInstrumentID();
      if (0 < vacancies.getOrDefault(instrumentID, 0) && !orchestra.contains(musician)) {
        conductor.registerMusician(musician);
        vacancies.merge(instrumentID, -1, (currCount, decrement) -> currCount + decrement);
        System.out.println(musician.getName() + " has been invited to the orchestra.");
      }
    }
  }

  /**
   * Counts the number of musicians needed to play any of the given compositions.
   *
   * @param compositions the compositions to be performed.
   * @return the number of musicians needed, keyed by instrument ID.
   */
  private static Map<Integer, Integer> countRequiredMusicians(List<Composition> compositions) {
    Map<Integer, Integer> required = new HashMap<>();

    for (Composition composition : compositions) {
      Map<Integer, Integer> scoreCounts = new HashMap<>();
      for (MusicScore score : composition.getScores()) {
        scoreCounts.merge(score.getInstrumentID(), 1, (currCount, increment) -> currCount + increment);
      }
      scoreCounts.forEach((instrumentID, count) -> required.merge(instrumentID, count, (currCount, newCount) -> Math.max(currCount, newCount)));
    }

    return required;
  }

  /**
   * Performs the given compositions one after another, pausing after each one.
   *
   * @param chosenCompositions the compositions to perform.
   */
  private void performCompositions(List<Composition> chosenCompositions) {
    try {
      for (Composition composition : chosenCompositions) {
        System.out.println("Now performing: " + composition.getName());
        conductor.playComposition(composition);
        Thread.sleep(PAUSE_LENGTH);
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  /** Gives each member in the orchestra a 50% chance of leaving. */
  private void removeMusicians() {
    for (Musician musician : conductor.getRegisteredMusicians()) {
      if (random.nextBoolean()) {
        conductor.unregisterMusician(musician);
        System.out.println(musician.getName() + " has left the orchestra.");
      }
    }
  }
}
