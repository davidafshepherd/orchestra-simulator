package dev.davidafshepherd.orchestrasimulator;

import static java.time.Duration.ofMillis;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import dev.davidafshepherd.orchestrasimulator.people.Person;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Violinist;
import dev.davidafshepherd.orchestrasimulator.utils.SoundSystem;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/** Tests for the musicians. */
@DisplayName("Test the musicians")
public class MusicianTests extends TestSimulator {

  /**
   * Test class for {@link Person}'s signature.
   *
   * @see TestSimulator.AbstractTestPerson
   */
  @Nested
  @DisplayName("Test people.Person's signature")
  public class TestPersonSignature extends AbstractTestPerson {

    /** Test the signature of {@link Person} class. */
    @Test
    @DisplayName("Test people.Person's signature")
    public void testPerson_Signature() {
      assertClass("");
      assertDeclaredField("", "name", String.class);
      assertConstructor("", String.class);
      assertMethod("", "getName", String.class);
    }
  }

  /**
   * Test class for {@link Person}'s specification.
   *
   * @see TestSimulator.AbstractTestPerson
   */
  @Nested
  @DisplayName("Test people.Person's specification")
  public class TestPersonSpecification extends AbstractTestPerson {

    @BeforeEach
    public void setup() {
      super.setup();
    }

    /** Test the {@link Person#getName()} method of {@link Person} class. */
    @Test
    @DisplayName("Test people.Person#getName()")
    public void testPerson_getName() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Constructor<?> personConstructor = assertConstructor(PRECONDITION, String.class);
            Method getNameMethod = assertMethod(PRECONDITION, "getName", String.class);
            getNameMethod.setAccessible(true);
            Object alice;

            try {
              alice = personConstructor.newInstance("Alice");
            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to set up");
              return;
            }

            try {
              Object name = getNameMethod.invoke(alice);
              assertEquals("Alice", name, ": Incorrect person's name");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to run the test");
            }
          });
    }
  }

  /**
   * Test class for {@link Musician}'s signature.
   *
   * @see TestSimulator.AbstractTestMusician
   */
  @Nested
  @DisplayName("Test people.musicians.Musician's signature")
  public class TestMusicianSignature extends AbstractTestMusician {

    /** Test the signature of {@link Musician} interface. */
    @Test
    @DisplayName("Test people.musicians.Musician's signature")
    public void testMusician_Signature() {
      assertInterface("");
      assertMethod("", "setSeat", void.class, int.class);
      assertMethod("", "readScore", void.class, INT_ARRAY_CLASS, boolean.class);
      assertMethod("", "playNextNote", void.class);
    }
  }

  /**
   * Test class for {@link Violinist}'s signature.
   *
   * @see TestSimulator.AbstractTestViolinist
   */
  @Nested
  @DisplayName("Test people.musicians.Violinist's signature")
  public class TestViolinistSignature extends AbstractTestViolinist {

    private Class<?> personClass;
    private Class<?> musicianInterface;
    private Class<?> soundSystemClass;

    @BeforeEach
    public void setup() {
      super.setup();
      personClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.Person");
      musicianInterface = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
      soundSystemClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "utils.SoundSystem");
    }

    /** Test the signature of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist's signature")
    public void testViolinist_Signature() {
      assertClass("");
      assertImplementOrExtend("", personClass);
      assertImplementOrExtend("", musicianInterface);

      assertInheritedField("", "instrumentID");
      assertInheritedField("", "notes", INTEGER_LIST_CLASS);
      assertInheritedField("", "nextNote", INTEGER_ITERATOR_CLASS);
      assertInheritedField("", "soundSystem", soundSystemClass);
      assertInheritedField("", "seat");
      assertInheritedField("", "loudness");

      assertConstructor("", String.class, soundSystemClass);
      assertAccessibleMethod("", "setSeat", void.class, int.class);

      assertConstructor("", String.class, soundSystemClass, int.class);
      assertAccessibleMethod("", "readScore", void.class, INT_ARRAY_CLASS, boolean.class);
      assertAccessibleMethod("", "playNextNote", void.class);
    }
  }

  /**
   * Test class for {@link Violinist}'s specification.
   *
   * @see TestSimulator.AbstractTestViolinist
   */
  @Nested
  @DisplayName("Test people.musicians.Violinist's specification")
  public class TestViolinistSpecification extends AbstractTestViolinist {

    private Class<?> soundSystemClass;
    private Constructor<?> soundSystemConstructor;

    @BeforeEach
    public void setup() {
      super.setup();
      assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.Person");
      assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "people.musicians.Musician");
      soundSystemClass = assertClassOrInterface(PRECONDITION, BASE_PACKAGE + "utils.SoundSystem");
      soundSystemConstructor = assertConstructor(soundSystemClass, "");
    }

    /** Test the {@link Violinist#Violinist(String, SoundSystem)} constructor of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist#Violinist(String, SoundSystem) constructor")
    public void testViolinist_constructor1() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Field soundSystemField = assertInheritedField(PRECONDITION, "soundSystem");
            Constructor<?> violinistConstructor = assertConstructor(PRECONDITION, String.class, soundSystemClass);
            Method getNameMethod = assertAccessibleMethod(PRECONDITION, "getName", String.class);
            Object soundSystem = null;

            try {
              soundSystem = soundSystemConstructor.newInstance();
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(PRECONDITION + ": Failed to create a sound system with SoundSystem()");
            }

            Object alice = null;
            try {
              alice = violinistConstructor.newInstance("Alice", soundSystem);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(": Failed to create a violinist with Violinist(String, SoundSystem)");
            }

            try {
              assertEquals((Object) "Alice", getNameMethod.invoke(alice), "Incorrect violinist's name");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to call Violinist#getName() method");
            }

            assertEquals((Object) soundSystem, soundSystemField.get(alice), "Incorrect violinist's SoundSystem");
          });
    }

    /** Test the {@link Violinist#Violinist(String, SoundSystem, int)} constructor of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist#Violinist(String, SoundSystem, int) constructor")
    public void testViolinist_constructor2() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Field seatField = assertInheritedField("", "seat");
            Field soundSystemField = assertInheritedField("", "soundSystem");
            Constructor<?> violinistConstructor = assertConstructor("", String.class, soundSystemClass, int.class);
            Method getNameMethod = assertAccessibleMethod("", "getName", String.class);

            try {
              Object soundSystem = soundSystemConstructor.newInstance();
              Object alice = violinistConstructor.newInstance("Alice", soundSystem, 3);
              assertEquals((Object) "Alice", getNameMethod.invoke(alice), "Incorrect violinist's name");
              assertEquals((Object) soundSystem, soundSystemField.get(alice), "Incorrect violinist's SoundSystem");
              assertEquals((Object) 3, seatField.get(alice), "Incorrect violinist's seat");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(": Failed to run the test");
            }
          });
    }

    /** Test the {@link Violinist#setSeat(int)} method of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist#setSeat(int)")
    public void testViolinist_setSeat() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Field seatField = assertInheritedField("", "seat");
            Constructor<?> violinistConstructor = assertConstructor("", String.class, soundSystemClass);
            Method setSeatMethod = assertAccessibleMethod("", "setSeat", void.class, int.class);
            Object alice = null;

            try {
              Object soundSystem = soundSystemConstructor.newInstance();
              alice = violinistConstructor.newInstance("Alice", soundSystem);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(": Failed to set up");
            }

            try {
              setSeatMethod.invoke(alice, 4);
              assertEquals((Object) 4, seatField.get(alice), "Incorrect violinist's seat");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to run the test");
            }
          });
    }

    /** Test the {@link Violinist#readScore(int[], boolean)} method of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist#readScore(int[], boolean)")
    public void testViolinist_readScore() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Field notesField = assertInheritedField("", "notes", INTEGER_LIST_CLASS);
            Constructor<?> violinistConstructor = assertConstructor("", String.class, soundSystemClass);
            Method readScoreMethod = assertAccessibleMethod("", "readScore", void.class, INT_ARRAY_CLASS, boolean.class);
            Object alice = null;

            try {
              Object soundSystem = soundSystemConstructor.newInstance();
              alice = violinistConstructor.newInstance("Alice", soundSystem);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(": Failed to set up");
            }

            try {
              int[] notes = {60, 61, 62};
              readScoreMethod.invoke(alice, notes, true);
              List<?> actualNotes = (List<?>) notesField.get(alice);
              Object[] expectedNotes = new Object[] {60, 61, 62};
              assertArrayEquals(expectedNotes, actualNotes.toArray(new Object[actualNotes.size()]), "Incorrect violinist's notes");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to run the test");
            }
          });
    }

    /** Test the {@link Violinist#playNextNote()} method of {@link Violinist} class. */
    @Test
    @DisplayName("Test people.musicians.Violinist#playNextNote()")
    public void testViolinist_playNextNote() {
      assertTimeout(
          ofMillis(5000),
          () -> {
            Field nextNoteField = assertInheritedField("", "nextNote", INTEGER_ITERATOR_CLASS);
            Constructor<?> violinistConstructor = assertConstructor("", String.class, soundSystemClass);
            Method setSeatMethod = assertAccessibleMethod("", "setSeat", void.class, int.class);
            Method readScoreMethod = assertAccessibleMethod("", "readScore", void.class, INT_ARRAY_CLASS, boolean.class);
            Method playNextNoteMethod = assertAccessibleMethod("", "playNextNote", void.class);
            Method setSilentModeMethod = assertMethod(soundSystemClass, "", "setSilentMode", void.class, boolean.class);
            Object alice = null;

            try {
              Object soundSystem = soundSystemConstructor.newInstance();
              setSilentModeMethod.invoke(soundSystem, true);
              alice = violinistConstructor.newInstance("Alice", soundSystem);
              int[] notes = {60, 61, 62};
              setSeatMethod.invoke(alice, 4);
              readScoreMethod.invoke(alice, notes, true);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
              e.printStackTrace();
              fail(": Failed to set up");
            }

            try {
              playNextNoteMethod.invoke(alice);
              Iterator<?> actualNextNote = (Iterator<?>) nextNoteField.get(alice);
              assertTrue(actualNextNote.hasNext(), "There should be more notes to play");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
              e.printStackTrace();
              fail(": Failed to run the test");
            }
          });
    }
  }
}
