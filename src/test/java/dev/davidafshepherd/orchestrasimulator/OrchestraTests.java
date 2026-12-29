package dev.davidafshepherd.orchestrasimulator;

import static java.time.Duration.ofMillis;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.davidafshepherd.orchestrasimulator.TestSimulator.AbstractTestOrchestra;
import dev.davidafshepherd.orchestrasimulator.orchestra.Orchestra;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/** Tests for the orchestra. */
@DisplayName("Test the orchestra")
public class OrchestraTests {

  /**
   * Test class for {@link Orchestra}'s signature.
   *
   * @see TestSimulator.AbstractTestOrchestra
   */
  @Nested
  @DisplayName("Test orchestra.Orchestra's signature")
  public class TestOrchestraSignature extends AbstractTestOrchestra {

    private Class<?> musicianInterface;

    @BeforeEach
    @Override
    public void setup() {
      super.setup();
      musicianInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
    }

    /** Test the signature of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra's signature")
    public void testOrchestra_Signature() {
      assertClass("");
      assertDeclaredField("", "seating", HashMap.class);
      assertConstructor("");
      assertMethod("", "sitDown", int.class, musicianInterface);
      assertMethod("", "isSeated", boolean.class, musicianInterface);
      assertMethod("", "standUp", void.class, musicianInterface);
    }
  }

  /**
   * Test class for {@link Orchestra}'s specification.
   *
   * @see TestSimulator.AbstractTestOrchestra
   */
  @Nested
  @DisplayName("Test orchestra.Orchestra's specification")
  public class TestOrchestraSpecification extends AbstractTestOrchestra {

    private Class<?> musicianInterface;
    private Class<?> soundSystemClass;
    private Class<?> violinistClass;

    @BeforeEach
    @Override
    public void setup() {
      super.setup();
      musicianInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
      soundSystemClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "utils.SoundSystem");
      violinistClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Violinist");
    }

    /** Test the {@link Orchestra#Orchestra()} constructor of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra#Orchestra() constructor")
    public void testOrchestra_constructor() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the field and constructor needed for the test.
            Field seatingField = assertDeclaredField(PRECONDITION, "seating", HashMap.class);
            Constructor<?> orchestraConstructor = assertConstructor(PRECONDITION);

            // Create a new orchestra.
            final Object[] orchestraArray = new Object[1];
            new TestConstructor(": Failed to create an orchestra with Orchestra()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                orchestraArray[0] = orchestraConstructor.newInstance();
              }
            }.run();
            Object orchestra = orchestraArray[0];

            // Get the seating.
            final HashMap<?, ?>[] seatingArray = new HashMap<?, ?>[1];
            new TestField(": Failed to get the seating field") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                seatingArray[0] = (HashMap<?, ?>) seatingField.get(orchestra);
              }
            }.run();
            Object seating = seatingArray[0];

            // Test if the seating is not null.
            assertNotNull(seating, "The seating arrangement should not be null");
          });
    }

    /** Test the {@link Orchestra#sitDown(Musician)} method of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra#sitDown(Musician)")
    public void testOrchestra_sitDown() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Field seatingField = assertDeclaredField(PRECONDITION, "seating", HashMap.class);
            Constructor<?> orchestraConstructor = assertConstructor(PRECONDITION);
            Method sitDownMethod = assertMethod(PRECONDITION, "sitDown", int.class, musicianInterface);

            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            Field seatField = assertInheritedField(violinistClass, PRECONDITION, "seat");
            Constructor<?> violinistConstructor = assertConstructor(violinistClass, PRECONDITION, String.class, soundSystemClass);

            // Create a new orchestra.
            final Object[] orchestraArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create an orchestra with Orchestra()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                orchestraArray[0] = orchestraConstructor.newInstance();
              }
            }.run();
            Object orchestra = orchestraArray[0];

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
              public void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                setSilentModeMethod.invoke(soundSystem, true);
              }
            }.run();

            // Create 2 violinists.
            final Object[] violinist = new Object[2];
            new TestConstructor(PRECONDITION + ": Failed to create 2 violinists with Violinist(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                violinist[0] = violinistConstructor.newInstance("Alice", soundSystem);
                violinist[1] = violinistConstructor.newInstance("Bob", soundSystem);
              }
            }.run();
            Object alice = violinist[0];
            Object bob = violinist[1];

            // Make Alice sit down.
            final Object[] resultArray = new Object[1];
            new TestMethod(": Failed to run orchestra.sitDown(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                resultArray[0] = sitDownMethod.invoke(orchestra, alice);
              }
            }.run();
            Object result = resultArray[0];
            assertEquals(0, result, "Incorrect return result for orchestra.sitDown(alice)");

            // Test if Alice is in the seating.
            final HashMap<?, ?>[] seatingArray = new HashMap<?, ?>[1];
            new TestField(PRECONDITION + ": Failed to get the seating field") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                seatingArray[0] = (HashMap<?, ?>) seatingField.get(orchestra);
              }
            }.run();
            HashMap<?, ?> seating = seatingArray[0];
            assertTrue(seating.containsValue(alice), "Alice should be added to the seating");

            // Find Alice's seat in the seating.
            int seat;
            for (seat = 0; seat < 16; seat++) {
              if (alice.equals(seating.get(seat))) {
                break;
              }
            }

            // Test if Alice has the same seat as in the seating.
            final int finalSeat1 = seat;
            new TestField(PRECONDITION + ": Failed to get the seat field for Alice") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                assertEquals(finalSeat1, seatField.get(alice), "Inconsistent seat for Alice and the orchestra");
              }
            }.run();

            // Make Alice sit down again.
            new TestMethod(": Failed to run orchestra.sitDown(alice)") {
              @Override
              public void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                resultArray[0] = sitDownMethod.invoke(orchestra, alice);
              }
            }.run();
            result = resultArray[0];
            assertEquals(2, result, "Incorrect return result for orchestra.sitDown(alice) again");

            // Make Bob sit down.
            new TestMethod(": Failed to run orchestra.sitDown(bob)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                resultArray[0] = sitDownMethod.invoke(orchestra, bob);
              }
            }.run();
            result = resultArray[0];
            assertEquals(0, result, "Incorrect return result for orchestra.sitDown(bob)");

            // Test if Bob is in the seating.
            new TestField(PRECONDITION + ": Failed to get the seating field") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                seatingArray[0] = (HashMap<?, ?>) seatingField.get(orchestra);
              }
            }.run();
            seating = seatingArray[0];
            assertTrue(seating.containsValue(bob), "Bob should be added to the seating");

            // Find Bob's seat in the seating.
            for (seat = 0; seat < 16; seat++) {
              if (bob.equals(seating.get(seat))) {
                break;
              }
            }

            // Test if Bob has the same seat as in the seating.
            final int finalSeat2 = seat;
            new TestField(PRECONDITION + ": Failed to get the seat field for Bob") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                assertEquals(finalSeat2, seatField.get(bob), "Inconsistent seat for Bob and the orchestra");
              }
            }.run();
          });
    }

    /** Test the {@link Orchestra#isSeated(Musician)} method of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra#isSeated(Musician)")
    public void testOrchestra_isSeated() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> orchestraConstructor = assertConstructor(PRECONDITION);
            Method sitDownMethod = assertMethod(PRECONDITION, "sitDown", int.class, musicianInterface);
            Method isSeatedMethod = assertMethod(PRECONDITION, "isSeated", boolean.class, musicianInterface);

            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            Constructor<?> violinistConstructor = assertConstructor(violinistClass, PRECONDITION, String.class, soundSystemClass);

            // Create a new orchestra.
            final Object[] orchestraArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create an orchestra with Orchestra()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                orchestraArray[0] = orchestraConstructor.newInstance();
              }
            }.run();
            Object orchestra = orchestraArray[0];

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
              public void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                setSilentModeMethod.invoke(soundSystem, true);
              }
            }.run();

            // Create 2 violinists.
            final Object[] violinist = new Object[2];
            new TestConstructor(PRECONDITION + ": Failed to create 2 violinists with Violinist(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                violinist[0] = violinistConstructor.newInstance("Alice", soundSystem);
                violinist[1] = violinistConstructor.newInstance("Bob", soundSystem);
              }
            }.run();
            Object alice = violinist[0];
            Object bob = violinist[1];

            // Make Alice sit down.
            new TestMethod(PRECONDITION + ": Failed to run orchestra.sitDown(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                sitDownMethod.invoke(orchestra, alice);
              }
            }.run();

            // Test if Alice is sat down.
            new TestMethod(": Failed to run orchestra.isSeated(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                assertEquals(true, isSeatedMethod.invoke(orchestra, alice), "Alice should be seated");
              }
            }.run();

            // Test if Bob is not sat down.
            new TestMethod(": Failed to run orchestra.isSeated(bob)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                assertEquals(false, isSeatedMethod.invoke(orchestra, bob), "Bob should not be seated");
              }
            }.run();
          });
    }

    /** Test the {@link Orchestra#standUp(Musician)} method of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra#standUp(Musician)")
    public void testOrchestra_standUp() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> orchestraConstructor = assertConstructor(PRECONDITION);
            Method sitDownMethod = assertMethod(PRECONDITION, "sitDown", int.class, musicianInterface);
            Method standUpMethod = assertMethod(PRECONDITION, "standUp", void.class, musicianInterface);
            Method isSeatedMethod = assertMethod(PRECONDITION, "isSeated", boolean.class, musicianInterface);

            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            Constructor<?> violinistConstructor = assertConstructor(violinistClass, PRECONDITION, String.class, soundSystemClass);

            // Create a new orchestra.
            final Object[] orchestraArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create an orchestra with Orchestra()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                orchestraArray[0] = orchestraConstructor.newInstance();
              }
            }.run();
            Object orchestra = orchestraArray[0];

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
              public void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                setSilentModeMethod.invoke(soundSystem, true);
              }
            }.run();

            // Create a violinist.
            final Object[] violinist = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create a violinist with Violinist(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                violinist[0] = violinistConstructor.newInstance("Alice", soundSystem);
              }
            }.run();
            Object alice = violinist[0];

            // Make Alice sit down.
            new TestMethod(PRECONDITION + ": Failed to run orchestra.sitDown(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                sitDownMethod.invoke(orchestra, alice);
              }
            }.run();

            // Make Alice stand up.
            new TestMethod(": Failed to run orchestra.standUp(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                standUpMethod.invoke(orchestra, alice);
              }
            }.run();

            // Test if Alice is not sat down.
            new TestMethod(": Failed to run orchestra.isSeated(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                assertEquals(false, isSeatedMethod.invoke(orchestra, alice), "Alice should not be seated now");
              }
            }.run();
          });
    }

    /** Test the {@link Orchestra#playNextNote()} method of {@link Orchestra} class. */
    @Test
    @DisplayName("Test orchestra.Orchestra#playNextNote()")
    public void testOrchestra_playNextNote() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            // Get the fields, constructors and methods needed for the test.
            Constructor<?> orchestraConstructor = assertConstructor(PRECONDITION);
            Method sitDownMethod = assertMethod(PRECONDITION, "sitDown", int.class, musicianInterface);
            Method playNextNoteMethod = assertMethod(PRECONDITION, "playNextNote", void.class);

            Constructor<?> soundSystemConstructor = assertConstructor(soundSystemClass, PRECONDITION);
            Method setSilentModeMethod = assertMethod(soundSystemClass, PRECONDITION, "setSilentMode", void.class, boolean.class);

            Field nextNoteField = assertInheritedField(violinistClass, PRECONDITION, "nextNote", INTEGER_ITERATOR_CLASS);
            Constructor<?> violinistConstructor = assertConstructor(violinistClass, PRECONDITION, String.class, soundSystemClass);
            Method readScoreMethod = assertAccessibleMethod(violinistClass, PRECONDITION, "readScore", void.class, INT_ARRAY_CLASS, boolean.class);

            // Create a new orchestra.
            final Object[] orchestraArray = new Object[1];
            new TestConstructor(PRECONDITION + ": Failed to create an orchestra with Orchestra()") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                orchestraArray[0] = orchestraConstructor.newInstance();
              }
            }.run();
            Object orchestra = orchestraArray[0];

            // Create a sound system.
            final Object[] soundSystemArray = new Object[1];
            new TestConstructor(
                PRECONDITION + ": Failed to create a sound system with SoundSystem()") {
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

            // Create 2 violinists.
            final Object[] violinist = new Object[2];
            new TestConstructor(PRECONDITION + ": Failed to create 2 violinists with Violinist(String, SoundSystem)") {
              @Override
              public void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                violinist[0] = violinistConstructor.newInstance("Alice", soundSystem);
                violinist[1] = violinistConstructor.newInstance("Bob", soundSystem);
              }
            }.run();
            Object alice = violinist[0];
            Object bob = violinist[1];

            // Make Alice sit down.
            new TestMethod(PRECONDITION + ": Failed to run orchestra.sitDown(alice)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                sitDownMethod.invoke(orchestra, alice);
              }
            }.run();

            // Make Bob sit down.
            new TestMethod(PRECONDITION + ": Failed to run orchestra.sitDown(bob)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                sitDownMethod.invoke(orchestra, bob);
              }
            }.run();

            // Make Alice read the score.
            int[] notes = {60};
            new TestMethod(PRECONDITION + ": Failed to run alice.readScore(notes, true)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                readScoreMethod.invoke(alice, notes, true);
              }
            }.run();

            // Make Bob read the score.
            new TestMethod(PRECONDITION + ": Failed to run bob.readScore(notes, true)") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                readScoreMethod.invoke(bob, notes, true);
              }
            }.run();

            // Make the orchestra play the next note.
            new TestMethod(PRECONDITION + ": Failed to run orchestra.playNextNote()") {
              @Override
              protected void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                playNextNoteMethod.invoke(orchestra);
              }
            }.run();

            // Test if both Alice and Bob play their notes.
            final Iterator<?>[] nextNote = new Iterator<?>[1];

            new TestField(PRECONDITION + ": Failed to get alice#nextNote") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                nextNote[0] = (Iterator<?>) nextNoteField.get(alice);
              }
            }.run();
            assertFalse(nextNote[0].hasNext(), "There should be NO more notes to play for Alice");

            new TestField(PRECONDITION + ": Failed to get bob#nextNote") {
              @Override
              public void testField() throws IllegalAccessException, IllegalArgumentException {
                nextNote[0] = (Iterator<?>) nextNoteField.get(bob);
              }
            }.run();
            assertFalse(nextNote[0].hasNext(), "There should be NO more notes to play for Bob");
          });
    }
  }
}
