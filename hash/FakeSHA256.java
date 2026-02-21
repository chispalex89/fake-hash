package org.pgodoy.hash;

public class FakeSHA256 {

  public static String shaHash256(String input) {
    int hash = 0;

    // Simple mixing of characters
    for (int i = 0; i < input.length(); i++) {
      hash = (hash * 31) ^ input.charAt(i);
    }

    // Convert to positive long for more space
    long extendedHash = Integer.toUnsignedLong(hash);

    // Expand to fake 256-bit (64 hex chars)
    StringBuilder fakeHash = new StringBuilder();

    for (int i = 0; i < 4; i++) {
      extendedHash = (extendedHash * 1103515245 + 12345) & 0xFFFFFFFFL;
      fakeHash.append(String.format("%08x", extendedHash));
    }

    return fakeHash.toString();
  }

  public static void main(String[] args) {
    String input = "hello world test 123";
    System.out.println("Input: " + input);
    System.out.println("Fake SHA-256: " + shaHash256(input));
  }
}