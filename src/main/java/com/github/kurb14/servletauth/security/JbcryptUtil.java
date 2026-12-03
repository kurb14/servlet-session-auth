package com.github.kurb14.servletauth.security;

import lombok.experimental.UtilityClass;
import org.mindrot.jbcrypt.BCrypt;

@UtilityClass
public class JbcryptUtil {


    private static final int ROUND = 10;

    public static String calculatePasswordHash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(ROUND));
    }

    public static boolean checkPassword(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }
}
