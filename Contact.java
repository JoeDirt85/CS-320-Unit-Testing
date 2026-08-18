
public class Contact {
    //declaration of class variables
   private final String contactId;
   private String firstName;
   private String lastName;
   private String phone;
   private String address;

   //Class constructor
public Contact(String contactId, String firstName, String lastName, String phone, String address) {
    //checks if contactId is or greater than 10
    if (contactId == null || contactId.length() > 10) {
        //if so, throws error exception
        throw new IllegalArgumentException("Invalid Contact ID, please enter a valid input.");
    }
    //sets the field with value
    this.contactId = contactId;

    //checks if firstname is null or greater than 10
    if (firstName == null || firstName.length() > 10) {
        //if so throws error exception
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    //sets the field with the value
    this.firstName = firstName;

    //checks if last name is null or greater than 10
    if (lastName == null || lastName.length() > 10) {
        //if so, throws error exception
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    //sets the field with the value
    this.lastName = lastName;

    //checks if phone number is null or if there aren't exactly 10 digits
    if (phone == null || !phone.matches("\\d{10}")) {
        //throws error exception if conditions are met
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    //sets the field with the value
    this.phone = phone;

    //checks if the address is null or greater than 30
    if (address == null || address.length() > 30) {
        //if so, throws error exception
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    //sets the field with the value
    this.address = address;
}

//contactId is a non-changeable variable so there is no setter
public String getContactId() {
    return contactId;
}

//getter and setter for firstName
public String getFirstName() {
    return firstName;
}
//sets the first name and uses error handling to ensure conditions are met
public void setFirstName(String firstName) {
    if (firstName == null || firstName.length() > 10) {
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    this.firstName = firstName;
}

//getter and setter for lastName
public String getLastName() {
    return lastName;
}
//sets the last name and uses error handling to ensure conditions are met
public void setLastName(String lastName) {
    if (lastName == null || lastName.length() > 10) {
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    this.lastName = lastName;
}

//getter and setter for phone
public String getPhone() {return phone;}
    //sets the phone number and uses error handling to ensure the conditions are met
public void setPhone(String phone) {
    if (phone == null || !phone.matches("\\d{10}")) {
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    this.phone = phone;
}

//getter and setter for address
public String getAddress() {
    return address;
}
//sets the address and uses error handling to ensure the conditions are met
public void setAddress(String address) {
    if (address == null || address.length() > 30) {
        throw new IllegalArgumentException("Invalid input, please enter a valid input.");
    }
    this.address = address;
}
}
