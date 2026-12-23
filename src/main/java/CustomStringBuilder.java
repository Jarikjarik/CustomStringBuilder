import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Objects;

public class CustomStringBuilder {

  private static final int DEFAULT_CAPACITY = 16;

  private char[] value;
  private int count;

  private final Deque<Snapshot> history = new ArrayDeque<>();

  public CustomStringBuilder() {
    this.value = new char[DEFAULT_CAPACITY];
    this.count = 0;
  }

  public CustomStringBuilder(String initialValue) {
    Objects.requireNonNull(initialValue);

    this.count = initialValue.length();
    this.value = new char[DEFAULT_CAPACITY + count];

    initialValue.getChars(0, count, this.value, 0);
  }

  public int length() {
    return count;
  }

  public int capacity() {
    return value.length;
  }

  @Override
  public String toString() {
    return new String(value, 0, count);
  }

  private void ensureCapacity(int minCapacity) {
    if (minCapacity > value.length) {
      int newCapacity = Math.max(value.length * 2 + 2, minCapacity);

      value = Arrays.copyOf(value, newCapacity);
    }
  }

  public CustomStringBuilder append(String str) {
    Objects.requireNonNull(str);

    if (str.isEmpty()) {
      return this;
    }

    saveSnapshot();

    int length = str.length();
    int newCount = count + length;

    ensureCapacity(newCount);

    str.getChars(0, length, value, count);

    count = newCount;

    return this;
  }

  public CustomStringBuilder append(char ch) {
    saveSnapshot();
    ensureCapacity(count + 1);

    value[count] = ch;
    count++;

    return this;
  }

  public CustomStringBuilder insert(int index, String str) {
    Objects.requireNonNull(str);

    if (index < 0 || index > count) {
      throw new IndexOutOfBoundsException(index);
    }

    if (str.isEmpty()) {
      return this;
    }

    saveSnapshot();

    int length = str.length();
    int newCount = count + length;

    ensureCapacity(newCount);

    System.arraycopy(value, index, value, index + length, count - index);

    str.getChars(0, length, value, index);

    count = newCount;

    return this;
  }

  public CustomStringBuilder delete(int start, int end) {
    if (start < 0 || start > count || start > end) {
      throw new StringIndexOutOfBoundsException();
    }

    end = Math.min(end, count);

    int length = end - start;

    if (length > 0) {
      saveSnapshot();

      System.arraycopy(value, end, value, start, count - end);

      count -= length;
    }

    return this;
  }

  private static class Snapshot {

    private final char[] value;
    private final int count;

    private Snapshot(char[] value, int count) {
      this.value = Arrays.copyOf(value, value.length);
      this.count = count;
    }
  }

  private void saveSnapshot() {
    history.push(new Snapshot(value, count));
  }

  public CustomStringBuilder undo() {
    if (history.isEmpty()) {
      return this;
    }

    Snapshot snapshot = history.pop();

    value = Arrays.copyOf(snapshot.value, snapshot.value.length);

    count = snapshot.count;

    return this;
  }
}
