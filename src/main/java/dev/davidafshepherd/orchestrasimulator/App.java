package dev.davidafshepherd.orchestrasimulator;

import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.utils.ConfigurationException;
import dev.davidafshepherd.orchestrasimulator.utils.ConfigurationReader;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;
import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.util.List;
import javax.sound.midi.MidiUnavailableException;

/** The entry point of the application. */
public class App {

  // Expected command-line usage.
  private static final String USAGE =
      "Usage: java -jar target/orchestra-simulator-1.0-SNAPSHOT.jar"
          + " <musicians_file> <compositions_file> <years>";

  /**
   * Runs the simulation described by the command-line arguments.
   *
   * @param args the musicians file, the compositions file and the number of years to simulate.
   */
  public static void main(String[] args) {
    // Check that all the command-line arguments were given.
    if (args.length != 3) {
      exitWithError(USAGE);
    }

    // Get the number of years to simulate.
    int years = parseYears(args[2]);

    // Create the simulator and run it for each year.
    try {
      SoundSystem soundSystem = new SoundSystem();
      List<Musician> musicians = new ConfigurationReader(args[0]).readMusicians(soundSystem);
      List<Composition> compositions = new ConfigurationReader(args[1]).readCompositions();
      OrchestraSimulator simulator = new OrchestraSimulator(soundSystem, musicians, compositions);

      for (int year = 1; year <= years; year++) {
        System.out.printf("%n--- Year %d ---%n", year);
        simulator.performForAYear();
      }
    } catch (IOException | InvalidPathException e) {
      exitWithError("Could not read file: " + e.getMessage());
    } catch (ConfigurationException e) {
      exitWithError("Invalid configuration file: " + e.getMessage());
    } catch (MidiUnavailableException e) {
      exitWithError("Could not open the sound system: " + e.getMessage());
    }
  }

  /**
   * Parses the number of years.
   *
   * @param value the text to parse.
   * @return the number of years.
   */
  private static int parseYears(String value) {
    int years = 0;

    try {
      years = Integer.parseInt(value);
    } catch (NumberFormatException e) {
      exitWithError("The number of years must be a whole number.\n" + USAGE);
    }

    if (years < 0) {
      exitWithError("The number of years cannot be negative.\n" + USAGE);
    }

    return years;
  }

  /**
   * Prints an error message and exits the application.
   *
   * @param message the message to print.
   */
  private static void exitWithError(String message) {
    System.err.println(message);
    System.exit(1);
  }
}
