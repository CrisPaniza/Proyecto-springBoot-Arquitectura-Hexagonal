package mintic.misiontic.ciclo3;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class GenerarHash {
    public static void main(String[] args) {
        String password = "Admin1234!";
        String hash = BCrypt.withDefaults().hashToString(12, password.toCharArray());
        System.out.println("Hash generado: " + hash);
    }
}