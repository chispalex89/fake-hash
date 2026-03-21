import java.security.MessageDigest;

public class FakeCrypto {

  public static byte[] opSha256(byte[] data) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      return digest.digest(data);
    } catch (Exception e) {
      throw new RuntimeException("Error in OP_SHA256", e);
    }
  }

  public static byte[] opHash256(byte[] data) {
    return opSha256(opSha256(data));
  }

  public static byte[] opHash160(byte[] data) {
    // Simulación: usar SHA-256 y truncar a 20 bytes
    byte[] sha = opSha256(data);
    byte[] result = new byte[20];
    System.arraycopy(sha, 0, result, 0, 20);
    return result;
  }
}
