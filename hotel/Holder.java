package hotel;

import java.io.Serializable;

public class Holder implements Serializable {

    DoubleRoom luxuryDoubleRoom[] =
            new DoubleRoom[10];

    DoubleRoom deluxeDoubleRoom[] =
            new DoubleRoom[20];

    SingleRoom luxurySingleRoom[] =
            new SingleRoom[10];

    SingleRoom deluxeSingleRoom[] =
            new SingleRoom[20];
}