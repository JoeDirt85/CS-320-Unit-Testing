import java.util.ArrayList;

public class ContactService {

    //declaration of contact list
    ArrayList<Contact> contacts = new ArrayList<Contact>();

    //method to add contact to list
    public boolean addContact(Contact contactId) {
        //checks if contact is null, if so, throws error exception
        if (contactId == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        //else branch if contact is not null
        else {
            //loops through list and searches for contact that matches contact ID
            for (Contact c : contacts) {
                if (c.getContactId().equals(contactId.getContactId())) {
                    //if match is found throws error exception
                    throw new IllegalArgumentException("Contact ID already exists.");
                }
            }
        }
        //if no match is found adds the contact and returns true
        contacts.add(contactId);
        return true;
    }

    //method uses to find and delete contacts using the contactId
    public boolean deleteContact(String contactId) {
        //checks if contact id is null, if so, throws error exception
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null.");
        }
        else {
            //loops through list searching for matching id
            for (int i = 0; i < contacts.size(); ++i) {
                //if match is found, removes it from the list and returns true
                if (contacts.get(i).getContactId().equals(contactId)) {
                    contacts.remove(i);
                    return true;
                }
            }
        }
        //if no match is found throws error exception
        throw new IllegalArgumentException("Contact ID cannot be found.");
    }

    //method to update contact name
    public boolean updateContactFirstName(String contactId, String firstName) {
        //checks if id is null and throws error exception if so
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null.");
        }
        else {
            //loops through list searching for matching id and sets firstname and returns true
            for (Contact c : contacts) {
                if (c.getContactId().equals(contactId)) {
                    if (firstName != null) {
                        c.setFirstName(firstName);
                    }
                    return true;
                }
            }
        }
        //no matching id, throws error exception
        throw new IllegalArgumentException("Contact ID  cannot be found.");
    }

    //method to update contact last name
    public boolean updateContactLastName(String contactId, String lastName) {
        //checks if id is null and throws error exception if so
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null.");
        }
        else {
            //loops through list searching for matching id and sets the lastname and returns true
            for (Contact c : contacts) {
                if (c.getContactId().equals(contactId)) {
                    if (lastName != null) {
                        c.setLastName(lastName);
                    }
                    return true;
                }
            }
        }
        //if no matching id, throws error exception
        throw new IllegalArgumentException("Contact ID cannot be found.");
    }

    //method used to update the contact phone
    public boolean updateContactPhone(String contactId, String phone) {
        //checks if the contact id is null, if so, throws error exception
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null.");
        }
        else {
            //loops through list looking for matching id and sets the phone if found
            for (Contact c : contacts) {
                if (c.getContactId().equals(contactId)) {
                    if (phone != null) {
                        c.setPhone(phone);
                    }
                    return true;
                }
            }
        }
        //if no matching id is found, throws error exception
        throw new IllegalArgumentException("Contact ID cannot be found.");
    }

    //method used for updating the contact address
    public boolean updateContactAddress(String contactId, String address) {
        //checks if contact id is null, if so, throws error exception
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null.");
        }
        else {
            //loops through the list looking for matching id and sets the address
            for (Contact c : contacts) {
                if (c.getContactId().equals(contactId)) {
                    if (address != null) {
                        c.setAddress(address);
                    }
                    return true;
                }
            }
        }
        //if no matching contact id, throws error exception
        throw new IllegalArgumentException("Contact ID cannot be found.");
    }


}
