package dev.davidafshepherd.orchestrasimulator;

import static java.time.Duration.ofMillis;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeout;

import dev.davidafshepherd.orchestrasimulator.TestSimulator.AbstractTestComposition;
import dev.davidafshepherd.orchestrasimulator.TestSimulator.AbstractTestConductor;
import dev.davidafshepherd.orchestrasimulator.TestSimulator.AbstractTestMusicScore;
import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.music.MusicScore;
import dev.davidafshepherd.orchestrasimulator.people.conductors.Conductor;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/** Tests for the conductor. */
@DisplayName("Test the conductor")
public class ConductorTests {

  /**
   * Test class for {@link MusicScore}'s signature.
   *
   * @see AbstractTestMusicScore
   */
  @Nested
  @DisplayName("Test music.MusicScore's signature")
  public class TestMusicScoreSignature extends AbstractTestMusicScore {

    /** Test the signature of {@link MusicScore} class. */
    @Test
    @DisplayName("Test music.MusicScore's signature")
    public void testMusicScore_Signature() {
      assertClass("");
      assertConstructor("", String.class, INT_ARRAY_CLASS, boolean.class);
      assertMethod("", "getInstrumentID", int.class);
      assertMethod("", "getNotes", INT_ARRAY_CLASS);
      assertMethod("", "isSoft", boolean.class);
    }
  }

  /**
   * Test class for {@link MusicScore}'s specification.
   *
   * @see AbstractTestMusicScore
   */
  @Nested
  @DisplayName("Test music.MusicScore's specification")
  public class TestMusicScoreSpecification extends AbstractTestMusicScore {

    /** Test the {@link MusicScore#MusicScore(String, int[], boolean)} constructor of {@link MusicScore} class. */
    @Test
    @DisplayName("Test music.MusicScore#MusicScore(String, int[], boolean) constructor")
    public void testMusicScore_Constructor() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the constructor needed for the test.
            Constructor<?> musicScoreConstructor = assertConstructor(PRECONDITION, String.class, INT_ARRAY_CLASS, boolean.class);

            // Create a music score.
            new TestConstructor(": Failed to create a music score with MusicScore(String, int[], boolean)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                musicScoreConstructor.newInstance("Piano", new int[] {60, 61}, true);
              }
            }.run();
          });
    }

    /** Test the {@link MusicScore#getInstrumentID()} method of {@link MusicScore} class. */
    @Test
    @DisplayName("Test music.MusicScore#getInstrumentID()")
    public void testMusicScore_getInstrumentID() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> musicScoreConstructor = assertConstructor(PRECONDITION, String.class, INT_ARRAY_CLASS, boolean.class);
            Method getInstrumentIDMethod = assertMethod("", "getInstrumentID", int.class);

            // Create a music score.
            final Object[] musicScoreArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a music score with MusicScore(String, int[], boolean)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                musicScoreArray[0] = musicScoreConstructor.newInstance("Violin", new int[] {60, 61}, true);
              }
            }.run();
            Object violinMusicScore = musicScoreArray[0];

            // Test if the music score has the correct instrument ID.
            new TestMethod(": Failed to call violinMusicScore.getInstrumentID()") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                assertEquals(41, getInstrumentIDMethod.invoke(violinMusicScore), "Incorrect ID for Violin");
              }
            }.run();
          });
    }

    /** Test the {@link MusicScore#getNotes()} method of {@link MusicScore} class. */
    @Test
    @DisplayName("Test music.MusicScore#getNotes()")
    public void testMusicScore_getNotes() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> musicScoreConstructor = assertConstructor(PRECONDITION, String.class, INT_ARRAY_CLASS, boolean.class);
            Method getNotesMethod = assertMethod(PRECONDITION, "getNotes", INT_ARRAY_CLASS);

            // Create a music score.
            final Object[] musicScoreArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a music score with MusicScore(String, int[], boolean)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                musicScoreArray[0] = musicScoreConstructor.newInstance("Violin", new int[] {60, 61}, true);
              }
            }.run();
            Object violinMusicScore = musicScoreArray[0];

            // Test if the music score has the correct notes.
            new TestMethod(": Failed to call violinMusicScore.getNotes()") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                int[] notes = (int[]) getNotesMethod.invoke(violinMusicScore);
                assertArrayEquals(new int[] {60, 61}, notes, "Incorrect notes for the music score");
              }
            }.run();
          });
    }

    /** Test the {@link MusicScore#isSoft()} method of {@link MusicScore} class. */
    @Test
    @DisplayName("Test music.MusicScore#isSoft()")
    public void testMusicScore_isSoft() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> musicScoreConstructor = assertConstructor(PRECONDITION, String.class, INT_ARRAY_CLASS, boolean.class);
            Method isSoftMethod = assertMethod(PRECONDITION, "isSoft", boolean.class);

            // Create a music score.
            final Object[] musicScoreArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a music score with MusicScore(String, int[], boolean)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                musicScoreArray[0] = musicScoreConstructor.newInstance("Violin", new int[] {60, 61}, true);
              }
            }.run();
            Object violinMusicScore = musicScoreArray[0];

            // Test if the music score is soft.
            new TestMethod(": Failed to call violinMusicScore.isSoft()") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                assertEquals(true, isSoftMethod.invoke(violinMusicScore), "The music score should be soft");
              }
            }.run();
          });
    }
  }

  /**
   * Test class for {@link Composition}'s signature.
   *
   * @see AbstractTestComposition
   */
  @Nested
  @DisplayName("Test music.Composition's signature")
  public class TestCompositionSignature extends AbstractTestComposition {

    Class<?> musicScoreArrayClass;

    @Override
    @BeforeEach
    public void setup() {
      super.setup();
      Class<?> musicScoreClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "music.MusicScore");
      Object musicScoreArray = Array.newInstance(musicScoreClass, 3);
      musicScoreArrayClass = musicScoreArray.getClass();
    }

    /** Test the signature of {@link Composition} class. */
    @Test
    @DisplayName("Test music.Composition's signature")
    public void testComposition_Signature() {
      assertInterface("");
      assertMethod("", "getName", String.class);
      assertMethod("", "addScore", void.class, String.class, STRING_LIST_CLASS, boolean.class);
      assertMethod("", "getScores", musicScoreArrayClass);
      assertMethod("", "getLength", int.class);
      assertMethod("", "getNoteLength", int.class);
    }
  }

  /**
   * Test class for {@link Conductor}'s signature.
   *
   * @see AbstractTestConductor
   */
  @Nested
  @DisplayName("Test people.conductors.Conductor's signature")
  public class TestConductorSignature extends AbstractTestConductor {

    Class<?> soundSystemClass;
    Class<?> personClass;
    Class<?> musicianInterface;
    Class<?> compositionInterface;

    @Override
    @BeforeEach
    public void setup() {
      super.setup();

      soundSystemClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "utils.SoundSystem");
      personClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.Person");
      musicianInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
      compositionInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "music.Composition");
    }

    /** Test the signature of {@link Conductor} class. */
    @Test
    @DisplayName("Test people.conductors.Conductor's signature")
    public void testConductor_Signature() {
      assertClass("");
      assertImplementOrExtend("", personClass);
      assertConstructor("", String.class, soundSystemClass);
      assertAccessibleMethod("", "registerMusician", void.class, musicianInterface);
      assertAccessibleMethod("", "playComposition", void.class, compositionInterface);
    }
  }

  /**
   * Test class for {@link Conductor}'s specification.
   *
   * @see AbstractTestConductor
   */
  @Nested
  @DisplayName("Test people.conductors.Conductor's specification")
  public class TestConductorSpecification extends AbstractTestConductor {

    Class<?> soundSystemClass;
    Class<?> personClass;
    Class<?> musicianInterface;
    Class<?> violinistClass;
    Class<?> compositionInterface;

    @Override
    @BeforeEach
    public void setup() {
      super.setup();
      soundSystemClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "utils.SoundSystem");
      personClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.Person");
      musicianInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
      violinistClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Violinist");
      compositionInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "music.Composition");
    }

    /** Test the {@link Conductor#Conductor(String, SoundSystem)} constructor of {@link Conductor} class. */
    @Test
    @DisplayName("Test people.conductors.Conductor#Conductor(String, SoundSystem) constructor")
    public void testConductor_constructor() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the constructors and method needed for the test.
            Constructor<?> conductorConstructor = assertConstructor(PRECONDITION, String.class, soundSystemClass);
            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            // Create a sound system.
            final Object[] soundSystemArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a sound system with SoundSystem()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                soundSystemArray[0] = soundSystemConstructor.newInstance();
              }
            }.run();
            Object soundSystem = soundSystemArray[0];

            new TestMethod(PRECONDITION + ": Failed to call soundSystem.setSilentMode(true)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                setSilentModeMethod.invoke(soundSystem, true);
              }
            }.run();

            // Create a conductor.
            new TestConstructor(": Failed to create a conductor with Conductor(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                conductorConstructor.newInstance("Bob Geldof", soundSystem);
              }
            }.run();
          });
    }

    /** Test the {@link Conductor#registerMusician(Musician)} method of {@link Conductor} class. */
    @Test
    @DisplayName("Test people.conductors.Conductor#registerMusician(Musician)")
    public void testConductor_registerMusician() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> conductorConstructor = assertConstructor(PRECONDITION, String.class, soundSystemClass);
            Method registerMusicianMethod = assertMethod(PRECONDITION, "registerMusician", void.class, musicianInterface);

            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            Constructor<?> violinistConstructor = assertConstructor(violinistClass, PRECONDITION, String.class, soundSystemClass);

            // Create a sound system.
            final Object[] soundSystemArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a sound system with SoundSystem()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                soundSystemArray[0] = soundSystemConstructor.newInstance();
              }
            }.run();
            Object soundSystem = soundSystemArray[0];

            new TestMethod(PRECONDITION + ": Failed to call soundSystem.setSilentMode(true)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                setSilentModeMethod.invoke(soundSystem, true);
              }
            }.run();

            // Create a conductor.
            final Object[] conductorArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a conductor with Conductor(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                conductorArray[0] = conductorConstructor.newInstance("Bob Geldof", soundSystem);
              }
            }.run();
            Object conductor = conductorArray[0];

            // Create a violinist.
            final Object[] violinist = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a violinist with Violinist(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                violinist[0] = violinistConstructor.newInstance("Alice", soundSystem);
              }
            }.run();
            Object alice = violinist[0];

            // Make the conductor register Alice.
            new TestMethod(": Failed to run conductor.registerMusician(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                registerMusicianMethod.invoke(conductor, alice);
              }
            }.run();
          });
    }
  }
}
