package hotel;

public class DoubleRoom extends SingleRoom {

    String secondName;
    String secondContact;
    String secondGender;

    DoubleRoom() {

        this.name = "";
        this.secondName = "";
    }

    DoubleRoom(String name,
               String contact,
               String gender,
               String secondName,
               String secondContact,
               String secondGender) {

        this.name = name;
        this.contact = contact;
        this.gender = gender;

        this.secondName = secondName;
        this.secondContact = secondContact;
        this.secondGender = secondGender;
    }
}