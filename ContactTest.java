import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class ContactTest {

   private Contact contact;

   @BeforeEach
   public void setUp() {
      // Initializes valid contact object before each test runs
      contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main St");
   }

   @Test
    void testContactClass() {
       Contact contact = new Contact("12345", "Josiah", "Roske", "9712464129", "1234 N Ivy rd");
       assertEquals("12345", contact.getContactId());
       assertEquals("Josiah", contact.getFirstName());
       assertEquals("Roske", contact.getLastName());
       assertEquals("9712464129", contact.getPhone());
       assertEquals("1234 N Ivy rd", contact.getAddress());
   }
   //Test the validation for the contact ID
   @Test
    void testContactIdValidation() {
      //tests against null value
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Josiah", "Roske", "9712464129", "1234 N Ivy rd"));
      //tests against value over 10 characters
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "Josiah", "Roske", "9712464129", "1234 N Ivy rd"));
      }

      //Tests the validation for the first name
   @Test
   void testFirstNameValidation() {
      //tests against null value
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", null, "Roske", "9712464129", "1234 N Ivy rd"));
      //tests against value over 10 characters
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah Roske", "Roske", "9712464129", "1234 N Ivy rd"));
   }

   //Tests the validation for the last name
   @Test
   void testLastNameValidation() {
      //tests against null value
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah", null, "9712464129", "1234 N Ivy rd"));
      //tests against value over 10 characters
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah", "Roske-tomphson", "9712464129", "1234 N Ivy rd"));
   }

   //Tests the validation for the phone number
   @Test
   void testPhoneValidation() {
      //tests against null value
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah", "Roske", null, "1234 N Ivy rd"));
      //tests against value over 10 characters
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("123456789011", "Josiah", "Roske", "97124641291", "1234 N Ivy rd"));
      //Tests against value under 10
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("12345678", "Josiah", "Roske", "971246412", "1234 N Ivy rd"));
   }

   //Tests the validation for the address
   @Test
   void testAddressValidation() {
      //tests against null value
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah", "Roske", "9712464129", null));
      //tests against value over 30 characters
      Assertions.assertThrows(IllegalArgumentException.class, () -> new Contact("1234", "Josiah", "Roske", "9712464129", "1234 N Ivy rd Portland, Oregon, United States Of America"));
   }

   //Setter Test
   //Tests the setter method for first name
   @Test
   void testSetFirstNameSuccess() {
      contact.setFirstName("Josiah");
      assertEquals("Josiah", contact.getFirstName());
   }
   //Tests the setter validation
   @Test
   void testSetFirstNameValidation() {
      // Tests against null value
      assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
      // Tests against value over 10
      assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Josiah Roske"));
   }

   //tests the setter method for the last name
   @Test
   void testSetLastNameSuccess() {
      contact.setLastName("Roske");
      assertEquals("Roske", contact.getLastName());
   }
   //Tests the setter validation
   @Test
   void testSetLastNameValidation() {
      // Tests against null value
      assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
      // Tests against value over 10
      assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Josiah Roske"));
   }

   //Tests the setter method for Phone
   @Test
   void testPhoneSuccess() {
      contact.setPhone("9712464129");
      assertEquals("9712464129", contact.getPhone());
   }
   //Tests the setter validation
   @Test
   void testSetPhoneValidation() {
      // Tests against null value
      assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
      // Tests against value over 10
      assertThrows(IllegalArgumentException.class, () -> contact.setPhone("97124641291"));
      //Tests against value under 10
      assertThrows(IllegalArgumentException.class, () -> contact.setPhone("971246412"));
   }

   //Tests the setter method for address
   @Test
   void testSetAddressSuccess() {
      contact.setAddress("1234 N Ivy rd");
      assertEquals("1234 N Ivy rd", contact.getAddress());
   }
   //Tests the setter validation
   @Test
   void testSetAddressValidation() {
      // Tests against null value
      assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
      // Tests against value over 30
      assertThrows(IllegalArgumentException.class, () -> contact.setAddress("1234 N Ivy rd Portland, Oregon United States Of America"));
   }

   }
