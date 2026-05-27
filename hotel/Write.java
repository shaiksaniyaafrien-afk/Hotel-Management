package hotel;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Write implements Runnable {

    Holder hotelData;

    Write(Holder hotelData) {

        this.hotelData = hotelData;
    }

    @Override
    public void run() {

        try {

            FileOutputStream file =
                    new FileOutputStream("backup.txt");

            ObjectOutputStream out =
                    new ObjectOutputStream(file);

            out.writeObject(hotelData);

            out.close();

        } catch (Exception e) {

            System.out.println(
                    "Error while saving data");
        }
    }
}