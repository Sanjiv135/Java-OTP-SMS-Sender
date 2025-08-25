import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import java.util.Random;
import java.util.Scanner;

public class OtpSender 
{

    public static final String ACCOUNT_SID = " ACCOUNT_SID";//replace your TWILIO ACCOUNT SID
    public static final String AUTH_TOKEN = " AUTH_TOKEN";//replace your TWILIO AUTH TOKEN
    public static final String TWILIO_PHONE_NUMBER = "TWILIO_PHONE_NUMBER"; //replace your TWILIO_PHONE_NUMBER

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter phone number with country code: ");
        String phoneNumber = scanner.nextLine();
        String otp = String.format("%06d", new Random().nextInt(999999));
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        Message message = Message.creator(
                new com.twilio.type.PhoneNumber(phoneNumber),
                new com.twilio.type.PhoneNumber(TWILIO_PHONE_NUMBER),"Your OTP is: " + otp).create();
        System.out.println("OTP sent successfully to " + phoneNumber);
        System.out.println("Twilio Message SID: " + message.getSid());
        System.out.print("Enter the OTP you received: ");
        String enteredOtp = scanner.nextLine();
        if (enteredOtp.equals(otp)) 
        {
            System.out.println("✅ OTP Verified Successfully! Access Granted.");
        } 
        else 
        {
            System.out.println("❌ Incorrect OTP! Access Denied.");
        }

        scanner.close();
    }
}

