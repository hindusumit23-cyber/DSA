// Password Generator

import java.util.Random;

public class pass_gen {

    static void password1() {
        Random rand = new Random();

        String domain = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!@#$%^&*+/";

        String password = "";

        for (int i = 0; i < 8; i++) {
            int index = rand.nextInt(domain.length());
            password += domain.charAt(index);
        }

        System.out.println("Password: " + password);
    }

    public static void main(String[] args) {
        password1();
    }
}