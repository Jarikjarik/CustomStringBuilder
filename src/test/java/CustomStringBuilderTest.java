import org.junit.Test;

import static org.junit.Assert.*;

public class CustomStringBuilderTest {

  @Test
  public void shouldAppendStringAndChar() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    builder.append(" World").append('!');

    assertEquals("Hello World!", builder.toString());
    assertEquals(12, builder.length());
  }

  @Test
  public void shouldInsertString() {
    CustomStringBuilder builder = new CustomStringBuilder("HelloWorld");

    builder.insert(5, " ");

    assertEquals("Hello World", builder.toString());
  }

  @Test
  public void shouldDeleteRange() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello World!");

    builder.delete(5, 11);

    assertEquals("Hello!", builder.toString());
    assertEquals(6, builder.length());
  }

  @Test
  public void shouldDeleteUntilEndWhenEndExceedsLength() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    builder.delete(2, 100);

    assertEquals("He", builder.toString());
  }

  @Test
  public void shouldUndoLastOperation() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    builder.append(" World");
    builder.undo();

    assertEquals("Hello", builder.toString());
  }

  @Test
  public void shouldUndoMultipleOperations() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    builder.append(" World");
    builder.insert(5, ",");
    builder.delete(5, 6);

    assertEquals("Hello World", builder.toString());

    builder.undo();
    assertEquals("Hello, World", builder.toString());

    builder.undo();
    assertEquals("Hello World", builder.toString());

    builder.undo();
    assertEquals("Hello", builder.toString());
  }

  @Test
  public void shouldRestoreCapacityAfterUndo() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    int initialCapacity = builder.capacity();

    builder.append("12345678901234567890");

    assertTrue(builder.capacity() > initialCapacity);

    builder.undo();

    assertEquals(initialCapacity, builder.capacity());
    assertEquals("Hello", builder.toString());
  }

  @Test
  public void shouldDoNothingWhenHistoryIsEmpty() {
    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    assertSame(builder, builder.undo());
    assertEquals("Hello", builder.toString());
  }
}
