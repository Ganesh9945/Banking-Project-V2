import java.util.Random;
public class OTPGenerator {
    public static int generateOTP() {
        Random rand = new Random();
        return 1000 + rand.nextInt(9000);
    }
}
