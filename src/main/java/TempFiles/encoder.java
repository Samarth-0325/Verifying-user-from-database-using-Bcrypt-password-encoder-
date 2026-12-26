package TempFiles;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class encoder {
    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String hashedPassword = encoder.encode("krish@123");

        System.out.println(hashedPassword);
    }
}
