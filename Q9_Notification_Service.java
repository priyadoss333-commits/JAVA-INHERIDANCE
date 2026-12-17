class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phoneNumber = s.phoneNumber;
        characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\\nSMS NOTIFICATION");
        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phoneNumber);

        if (message.length() > characterLimit) {
            System.out.println("Message: " + message.substring(0, characterLimit));
        } else {
            System.out.println("Message: " + message);
        }
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceId = p.deviceId;
        priority = p.priority;
    }

    void send() {
        System.out.println("\\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

class Main {
    public static void main(String[] args) {
        EmailNotification email = new EmailNotification(
            "Arun", "Your order has been shipped", "Order Update", true);
        SMSNotification sms = new SMSNotification(
            "Arun", "Your order has been shipped", "9876543210", 15);
        PushNotification push = new PushNotification(
            "Arun", "Your order has been shipped", "DEVICE123", "High");

        // Copy constructors preserve all channel-specific details.
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
