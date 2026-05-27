package hotel;

public class NotAvailable extends Exception {

    @Override
    public String toString() {

        return "Room Not Available!";
    }
}