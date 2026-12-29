package dev.davidafshepherd.orchestrasimulator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;

/** Abstract class for testing the signature of a class. */
public abstract class AbstractTestClass {

  /** The start of the full name of every class in the project. */
  public static final String BASE_PACKAGE = "dev.davidafshepherd.orchestrasimulator.";

  public static String PRECONDITION = "**Precondition**";
  public static Class<?> INT_ARRAY_CLASS = Array.newInstance(int.class, 0).getClass();
  public static Class<?> INTEGER_LIST_CLASS = List.class;
  public static Class<?> INTEGER_ITERATOR_CLASS = Iterator.class;
  public static Class<?> STRING_LIST_CLASS = List.class;

  /** The class under test. */
  protected Class<?> clazz;

  /**
   * Returns the class under test.
   *
   * @return the class under test.
   */
  protected abstract Class<?> getTestClass();

  /** Fetches the class under test before each test. */
  @BeforeEach
  public void setup() {
    clazz = this.getTestClass();
  }

  /**
   * Asserts that the class under test is a class.
   *
   * @param message the message for testing.
   */
  public void assertClass(String message) {
    assertClass(clazz, message);
  }

  /**
   * Asserts that the input class is a class.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   */
  public void assertClass(Class<?> clazz, String message) {
    assertNotNull(clazz, message + ": clazz should not be null");
    assertFalse(clazz.isInterface(), message + ": " + clazz + " should be a class");
  }

  /**
   * Asserts that the class under test is an interface.
   *
   * @param message the message for testing.
   */
  public void assertInterface(String message) {
    assertInterface(clazz, message);
  }

  /**
   * Asserts that the input class is an interface.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   */
  public static void assertInterface(Class<?> clazz, String message) {
    assertNotNull(clazz, message + ": clazz should not be null");
    assertTrue(clazz.isInterface(), message + ": " + clazz + " should be an interface");
  }

  /**
   * Asserts that a class or interface with the given name exists.
   *
   * @param message the message for testing.
   * @param name the name of the class/interface.
   * @return the class/interface with the given name.
   */
  public static Class<?> assertClassOrInterface(String message, String name) {
    Class<?> clazz = getClassOrInterface(name);

    if (clazz == null) {
      fail(message + ": Cannot find class/interface " + name);
      return null;
    }

    return clazz;
  }

  /**
   * Returns the class or interface with the given name.
   *
   * @param name the name of the class/interface.
   * @return the class/interface with the given name or <code>null</code> if none exists.
   */
  public static Class<?> getClassOrInterface(String name) {
    try {
      return Class.forName(name);
    } catch (ClassNotFoundException e) {
      return null;
    }
  }

  /**
   * Asserts that the class under test implements or extends another class or interface.
   *
   * @param message the message for testing.
   * @param expectedSuperClass the expected superclass or interface of the class under test.
   */
  public void assertImplementOrExtend(String message, Class<?> expectedSuperClass) {
    String notTrueMessage = message + ": " + clazz + " is not an instance of " + expectedSuperClass;
    assertTrue(expectedSuperClass.isAssignableFrom(clazz), notTrueMessage);
  }

  /**
   * Asserts that the class under test declares a field with the given name and type.
   *
   * @param message the message for testing.
   * @param name the field name.
   * @param type the field type.
   * @return the field with the given name and type.
   */
  public Field assertDeclaredField(String message, String name, Class<?> type) {
    try {
      Field actualField = clazz.getDeclaredField(name);
      Class<?> actualType = actualField.getType();
      String notEqualsMessage = message + ": Incorrect type for " + name;
      assertEquals(type, actualType, notEqualsMessage);
      actualField.setAccessible(true);
      return actualField;
    } catch (NoSuchFieldException e) {
      fail(message + ": Cannot find the field named " + name + " in class " + clazz.getName());
    } catch (SecurityException e) {
      fail(message + ": Unexpected Security Exception");
    }
    return null;
  }

  /**
   * Asserts that the class under test declares or inherits a field with the given name.
   *
   * @param message the message for testing.
   * @param name the field name.
   * @return the field with the given name.
   */
  public Field assertInheritedField(String message, String name) {
    return assertInheritedField(clazz, message, name);
  }

  /**
   * Asserts that the class under test declares or inherits a field with the given name and type.
   *
   * @param message the message for testing.
   * @param name the field name.
   * @param type the field type.
   * @return the field with the given name and type.
   */
  public Field assertInheritedField(String message, String name, Class<?> type) {
    return assertInheritedField(clazz, message, name, type);
  }

  /**
   * Asserts that the input class declares or inherits a field with the given name.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   * @param name the field name.
   * @return the field with the given name.
   */
  public static Field assertInheritedField(Class<?> clazz, String message, String name) {
    try {
      Field field = clazz.getDeclaredField(name);
      field.setAccessible(true);
      return field;
    } catch (NoSuchFieldException e) {
      Class<?> superclass = clazz.getSuperclass();
      if (superclass == null) {
        fail(message + ": Cannot find the inherited field named " + name + " in class " + clazz.getName());
      }
      return assertInheritedField(superclass, message, name);
    } catch (SecurityException e) {
      fail(message + ": Unexpected Security Exception");
    }
    return null;
  }

  /**
   * Asserts that the input class declares or inherits a field with the given name and type.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   * @param name the field name.
   * @param type the field type.
   * @return the field with the given name and type.
   */
  public static Field assertInheritedField(Class<?> clazz, String message, String name, Class<?> type) {
    Field field = assertInheritedField(clazz, message, name);
    String notEqualsMessage = message + ": Incorrect type for " + name;
    assertEquals(type, field.getType(), notEqualsMessage);
    return field;
  }

  /**
   * Asserts that the class under test has a constructor with the given parameter types.
   *
   * @param message the message for testing.
   * @param parameterTypes the parameter types.
   * @return the constructor with the given parameter types.
   */
  public Constructor<?> assertConstructor(String message, Class<?>... parameterTypes) {
    return assertConstructor(clazz, message, parameterTypes);
  }

  /**
   * Asserts that the input class has a constructor with the given parameter types.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   * @param parameterTypes the parameter types.
   * @return the constructor with the given parameter types.
   */
  public static Constructor<?> assertConstructor(Class<?> clazz, String message, Class<?>... parameterTypes) {
    try {
      Constructor<?> constructor = clazz.getDeclaredConstructor(parameterTypes);
      constructor.setAccessible(true);
      return constructor;
    } catch (NoSuchMethodException e) {
      fail(message + ": Cannot find the constructor for " + clazz + " with parameter types " + Arrays.toString(parameterTypes));
    } catch (SecurityException e) {
      fail(message + ": Unexpected Security Exception");
    }
    return null;
  }

  /**
   * Asserts that the class under test has a public method with the given signature.
   *
   * @param message the message for testing.
   * @param name the name of the method.
   * @param returnType the expected return type of the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature.
   */
  public Method assertMethod(String message, String name, Class<?> returnType, Class<?>... parameterTypes) {
    return assertMethod(clazz, message, name, returnType, parameterTypes);
  }

  /**
   * Asserts that the input class has a public method with the given signature.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   * @param name the name of the method.
   * @param returnType the expected return type of the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature.
   */
  public static Method assertMethod(Class<?> clazz, String message, String name, Class<?> returnType, Class<?>... parameterTypes) {
    try {
      Method actualMethod = clazz.getMethod(name, parameterTypes);
      String notEqualsMessage = message + ": Incorrect return type for method " + name + " with parameter types " + Arrays.toString(parameterTypes);
      assertEquals(returnType, actualMethod.getReturnType(), notEqualsMessage);
      actualMethod.setAccessible(true);
      return actualMethod;
    } catch (NoSuchMethodException e) {
      fail(message + ": Cannot find method " + name + " with parameter types " + Arrays.toString(parameterTypes));
    } catch (SecurityException e) {
      fail(message + ": Unexpected Security Exception");
    }
    return null;
  }

  /**
   * Asserts that the class under test has an accessible method with the given signature.
   *
   * @param message the message for testing.
   * @param name the name of the method.
   * @param returnType the expected return type for the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature.
   */
  public Method assertAccessibleMethod(String message, String name, Class<?> returnType, Class<?>... parameterTypes) {
    return assertAccessibleMethod(clazz, message, name, returnType, parameterTypes);
  }

  /**
   * Asserts that the input class has an accessible method with the given signature.
   *
   * @param clazz the input class.
   * @param message the message for testing.
   * @param name the name of the method.
   * @param returnType the expected return type for the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature.
   */
  public static Method assertAccessibleMethod(Class<?> clazz, String message, String name, Class<?> returnType, Class<?>... parameterTypes) {
    try {
      Method actualMethod = getAccessibleMethod(clazz, name, parameterTypes);
      String nullMessage = message + ": Cannot find method " + name + " with parameter types " + Arrays.toString(parameterTypes) + " for " + clazz;
      assertNotNull(actualMethod, nullMessage);
      String notEqualsMessage = message + ": Incorrect return type for method " + name + " with parameter types " + Arrays.toString(parameterTypes);
      assertEquals(returnType, actualMethod.getReturnType(), notEqualsMessage);
      actualMethod.setAccessible(true);
      return actualMethod;
    } catch (NoSuchMethodException e) {
      fail(message + ": Cannot find method " + name + " with parameter types " + Arrays.toString(parameterTypes) + " for " + clazz);
    } catch (SecurityException e) {
      fail(message + ": Unexpected Security Exception");
    }
    return null;
  }

  /**
   * Returns the method with the given signature that the input class declares or inherits.
   *
   * @param clazz the input class.
   * @param name the name of the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature.
   * @throws SecurityException if unexpected security exception in getting declared method.
   * @throws NoSuchMethodException if no accessible method with the matching signature is found.
   */
  private static Method getAccessibleMethod(Class<?> clazz, String name, Class<?>... parameterTypes) throws SecurityException, NoSuchMethodException {
    try {
      return clazz.getDeclaredMethod(name, parameterTypes);
    } catch (NoSuchMethodException e) {
      Class<?> superclass = clazz.getSuperclass();
      if (superclass == null) {
        throw e;
      }
      return getIndirectAccessibleMethod(superclass, name, parameterTypes);
    }
  }

  /**
   * Returns the method with the given signature that subclasses of the input class can inherit.
   *
   * @param clazz the input class.
   * @param name the name of the method.
   * @param parameterTypes the parameter types.
   * @return the method matching the input signature or <code>null</code> if it is private.
   * @throws SecurityException if unexpected security exception in getting declared method.
   * @throws NoSuchMethodException if no accessible method with the matching signature is found.
   */
  private static Method getIndirectAccessibleMethod(Class<?> clazz, String name, Class<?>... parameterTypes) throws SecurityException, NoSuchMethodException {
    try {
      Method declaredMethod = clazz.getDeclaredMethod(name, parameterTypes);
      if (Modifier.isPrivate(declaredMethod.getModifiers())) {
        return null;
      }
      return declaredMethod;
    } catch (NoSuchMethodException e) {
      Class<?> superclass = clazz.getSuperclass();
      if (superclass == null) {
        throw e;
      }
      return getIndirectAccessibleMethod(superclass, name, parameterTypes);
    }
  }

  /** Abstract class for testing a constructor. */
  protected abstract static class TestConstructor {

    private final String message;

    protected TestConstructor(String message) {
      this.message = message;
    }

    public abstract void testConstructor() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException;

    public void run() {
      try {
        testConstructor();
      } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
        e.printStackTrace();
        fail(message);
      }
    }
  }

  /** Abstract class for testing a field. */
  protected abstract static class TestField {

    private final String message;

    protected TestField(String message) {
      this.message = message;
    }

    public abstract void testField() throws IllegalAccessException, IllegalArgumentException;

    public void run() {
      try {
        testField();
      } catch (IllegalAccessException | IllegalArgumentException e) {
        e.printStackTrace();
        fail(message);
      }
    }
  }

  /** Abstract class for testing a method. */
  protected abstract static class TestMethod {

    private final String message;

    protected TestMethod(String message) {
      this.message = message;
    }

    protected abstract void testMethod() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException;

    public void run() {
      try {
        testMethod();
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
        e.printStackTrace();
        fail(message);
      }
    }
  }
}
