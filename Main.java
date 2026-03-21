public class Main {
  public static void main(String[] args) {
    String input = "otherPassword.";
    byte[] data = input.getBytes();

    byte[] sha256 = FakeCrypto.opSha256(data);
    byte[] hash256 = FakeCrypto.opHash256(data);
    byte[] hash160 = FakeCrypto.opHash160(data);

    System.out.println("Input: " + input);
    System.out.println("OP_SHA256: " + bytesToHex(sha256));
    System.out.println("OP_HASH256: " + bytesToHex(hash256));
    System.out.println("OP_HASH160: " + bytesToHex(hash160));
  }

  private static String bytesToHex(byte[] bytes) {
    StringBuilder sb = new StringBuilder();
    for (byte b : bytes) {
      sb.append(String.format("%02x", b));
    }
    return sb.toString();
  }
}
