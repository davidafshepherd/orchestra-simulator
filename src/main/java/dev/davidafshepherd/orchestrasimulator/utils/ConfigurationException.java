package dev.davidafshepherd.orchestrasimulator.utils;

/** An error thrown when a configuration file does not follow the expected format. */
public class ConfigurationException extends Exception {

  /**
   * Creates an exception.
   *
   * @param message the description of the problem.
   */
  public ConfigurationException(String message) {
    super(message);
  }

  /**
   * Creates an exception that was caused by another one.
   *
   * @param message the description of the problem.
   * @param cause the exception that caused this one.
   */
  public ConfigurationException(String message, Throwable cause) {
    super(message, cause);
  }
}
