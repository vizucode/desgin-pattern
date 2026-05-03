import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class EmailService implements Observer {
    public void update(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SMSService implements Observer {
    public void update(String message) {
        System.out.println("SMS sent: " + message);
    }
}


class BookingService {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    public void notifyObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }

    public void bookRoom(String user) {
        System.out.println(user + " booked a room.");
        notifyObservers("Booking confirmed for " + user);
    }
}

public class Main {
    public static void main(String[] args) {
        BookingService booking = new BookingService();

        booking.addObserver(new EmailService());
        booking.addObserver(new SMSService());

        booking.bookRoom("Andi");
    }
}
