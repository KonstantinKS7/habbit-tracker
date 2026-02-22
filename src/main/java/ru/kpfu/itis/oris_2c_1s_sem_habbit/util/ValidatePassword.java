package ru.kpfu.itis.oris_2c_1s_sem_habbit.util;

public class ValidatePassword {
    private static final int MIN_PASSWORD_LENGTH = 8;

    public static boolean validatePassword(String password) {
        return password.length() >= MIN_PASSWORD_LENGTH;
    }
}
