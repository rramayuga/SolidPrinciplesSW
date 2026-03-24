public class SmartPhone implements Callable, Messageable, Browsable, CameraCapable {

    public void makeCall(String number) {
        System.out.println("Calling " + number);
    }

    public void sendSMS(String number, String message) {
        System.out.println("Sending SMS to " + number);
    }

    public void browseWeb(String url) {
        System.out.println("Browsing " + url);
    }

    public void takePicture() {
        System.out.println("Taking picture");
    }
}