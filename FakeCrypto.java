import java.security.MessageDigest;
import java.util.Arrays;

public class FakeCrypto {

  public static byte[] opSha256(byte[] data) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      return digest.digest(data);
    } catch (Exception e) {
      throw new RuntimeException("Error in OP_SHA256", e);
    }
  }

  public static byte[] hash160Student(byte[] data) {
  try {
      // Simulación: usar SHA-256 y truncar a 20 bytes
      MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
      MessageDigest ripem160 = MessageDigest.getInstance("RIPEMD160", "BC");
      byte[] sha = sha256.digest(data);
      return ripem160.digest(sha);
    } catch (Exception e) {
      throw new RuntimeException("Error in HASH160", e);
    }
  }

  public static byte[] opHash256(byte[] data) {
    return opSha256(opSha256(data));
  }

  public static byte[] opHash160(byte[] data) {
    // Simulación: usar SHA-256 y truncar a 20 bytes
    byte[] sha = opSha256(data);
    return opSha256(sha); // Simulación: usar SHA-256 y truncar a 20 bytes
    // byte[] result = new byte[20];
    // System.arraycopy(sha, 0, result, 0, 20);
    // return result;
  }

  public static boolean opCheckSig(byte[] signature, byte[] pubKey) {
    byte[] expected = opSha256(pubKey);
    return Arrays.equals(signature, expected);
  }

  public static void opCheckSigVerify(byte[] signature, byte[] pubKey) {
    if (!opCheckSig(signature, pubKey)) {
      throw new RuntimeException("OP_CHECKSIGVERIFY failed");
    }
  }
}
