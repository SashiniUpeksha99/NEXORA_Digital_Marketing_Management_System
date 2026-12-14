package lk.ijse.nexora.model.core;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.*;
import java.util.*;

public final class Passwords {

    private static final int ITERATIONS=210_000;

    private Passwords() {

    }

    public static String hash(String password) {

        if(password==null || password.length()<8 || password.length()>256)
            throw new BackendException("Passwords must contain between 8 and 256 characters.");
        byte[] salt=new byte[16];
        new SecureRandom().nextBytes(salt);

        return "pbkdf2$"+ITERATIONS+"$"+Base64.getEncoder().encodeToString(salt)+"$"+Base64.getEncoder().encodeToString(derive(password,salt,ITERATIONS));
    }

    public static boolean verify(String password,String encoded) {
        if(password==null || password.length()>256 || encoded==null) return false;

        try {
            String[] p=encoded.split("\\$");

            if(p.length!=4 || !p[0].equals("pbkdf2")) return false;

            int iterations=Integer.parseInt(p[1]);
            if(iterations<100_000 || iterations>1_000_000)return false;

            return MessageDigest.isEqual(Base64.getDecoder().decode(p[3]),derive(password,Base64.getDecoder().decode(p[2]),iterations));

        } catch(RuntimeException e) {
            return false;
        }
    }

    private static byte[] derive(String password,byte[] salt,int iterations) {

        PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,iterations,256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();

        } catch(GeneralSecurityException e) {

            throw new IllegalStateException(e);

        } finally {spec.clearPassword();}
    }
}
