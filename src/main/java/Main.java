public class Main {

  public static void main(String[] args) {

    CustomStringBuilder builder = new CustomStringBuilder("Hello");

    System.out.println("До: " + builder.capacity());

    builder.append("12345678901234567890");

    System.out.println("После append: " + builder.capacity());

    builder.undo();

    System.out.println("После undo: " + builder.capacity());
    System.out.println("Строка: " + builder);
  }
}