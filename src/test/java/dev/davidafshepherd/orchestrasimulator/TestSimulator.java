package dev.davidafshepherd.orchestrasimulator;

import dev.davidafshepherd.orchestrasimulator.music.Composition;
import dev.davidafshepherd.orchestrasimulator.music.MusicScore;
import dev.davidafshepherd.orchestrasimulator.orchestra.Orchestra;
import dev.davidafshepherd.orchestrasimulator.people.Person;
import dev.davidafshepherd.orchestrasimulator.people.conductors.Conductor;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Cellist;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Musician;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Pianist;
import dev.davidafshepherd.orchestrasimulator.people.musicians.Violinist;

/** Abstract class for testing the Orchestra Simulator. */
public abstract class TestSimulator {

  /** Abstract test class for {@link Person}. */
  protected abstract static class AbstractTestPerson extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.Person");
    }
  }

  /** Abstract test class for {@link Musician}. */
  protected abstract static class AbstractTestMusician extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.musicians.Musician");
    }
  }

  /** Abstract test class for {@link Violinist}. */
  protected abstract static class AbstractTestViolinist extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.musicians.Violinist");
    }
  }

  /** Abstract test class for {@link Cellist}. */
  protected abstract static class AbstractTestCellist extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.musicians.Cellist");
    }
  }

  /** Abstract test class for {@link Pianist}. */
  protected abstract static class AbstractTestPianist extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.musicians.Pianist");
    }
  }

  /** Abstract test class for {@link Orchestra}. */
  protected abstract static class AbstractTestOrchestra extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "orchestra.Orchestra");
    }
  }

  /** Abstract test class for {@link MusicScore}. */
  protected abstract static class AbstractTestMusicScore extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "music.MusicScore");
    }
  }

  /** Abstract test class for {@link Composition}. */
  protected abstract static class AbstractTestComposition extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "music.Composition");
    }
  }

  /** Abstract test class for {@link Conductor}. */
  protected abstract static class AbstractTestConductor extends AbstractTestClass {

    protected Class<?> getTestClass() {
      return assertClassOrInterface("", BASE_PACKAGE + "people.conductors.Conductor");
    }
  }
}
