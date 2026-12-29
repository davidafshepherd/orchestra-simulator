package dev.davidafshepherd.orchestrasimulator.people;

/** A named person. */
public class Person {

  private final String name;

  /**
   * Creates a person.
   *
   * @param name the name of the person.
   */
  public Person(String name) {
    this.name = name;
  }

  /**
   * Returns the name of the person.
   *
   * @return the name of the person.
   */
  public String getName() {
    return name;
  }
}
