import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.IllformedLocaleException;

class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    //tests the add contact method for successfully adding a contact
    @Test
    void testAddContact() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        assertTrue(service.addContact(contact));
    }
    //tests by trying to add duplicate contact
    @Test
    void testAddDuplicate() {
        Contact contact1 = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        Contact contact2 = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact2));
    }

    //tests the error handling for trying to add null contact
    @Test
    void addContactNull() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    //Tests the delete contact method for success
    @Test
    void testDeleteContact() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        //uses ID to find and delete
        assertTrue(service.deleteContact("1234"));
    }

    //tests out deleting a null contact
    @Test
    void testDeleteContactNull() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    //tests deleting non-existent contact
    @Test
    void testDeleteContactNotFound() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("123"));

    }

    //Tests the method to update contact first name
    @Test
    void testUpdateContactFirstName() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertTrue(service.updateContactFirstName("1234", "Haley"));
    }

    //tests the update exception for null value
    @Test
    void testUpdateContactFirstNameNull() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactFirstName(null, "Haley"));
    }

    //tests the update exception for handling id not found
    @Test
    void testUpdateContactFistNameNotFound() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactFirstName("1", "Haley"));
    }

    //tests the method to update contact last name
    @Test
    void testUpdateContactLastName() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertTrue(service.updateContactLastName("1234", "Patterson"));
    }

    //tests the update last name error exception for null id
    @Test
    void testUpdateContactLastNameNull() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactLastName(null, "Patterson"));
    }

    //tests the update last name error handling id not found
    @Test
    void updateContactLastNameNotFound() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactLastName("1", "Patterson"));
    }

    //tests the method for updating contact phone number
    @Test
    void updateContactPhone() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertTrue(service.updateContactPhone("1234", "9213264129"));
    }

    //tests the update phone null id handling
    @Test
    void updateContactPhoneNull() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactPhone(null, "9712364129"));
    }

    //tests the update phone handling for id not found
    @Test
    void updateContactPhoneNotFound() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactPhone("1", "9712364129"));
    }

    //tests the method for updating the contact address
    @Test
    void updateContactAddress() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertTrue(service.updateContactAddress("1234", "127 S Oak st"));
    }

    //tests the error handling for update address if id is null
    @Test
    void updateContactAddressNull() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactAddress(null, "123 S Oak st"));
    }

    //tests the error handling for update contact address for non-existent id
    @Test
    void updateContactAddressNotFound() {
        Contact contact = new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateContactAddress("1", "123 S Oak st"));
    }
}
