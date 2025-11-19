package seguridad;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {

    // Generar hash
    public static String hash(String plainText) {
        return BCrypt.hashpw(plainText, BCrypt.gensalt());
    }

    // Validar contraseña
    public static boolean verify(String plainText, String hashed) {
        return BCrypt.checkpw(plainText, hashed);
    }
}
