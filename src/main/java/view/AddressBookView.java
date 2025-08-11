package view;

import model.Contact;
import java.util.List;
public class AddressBookView {
public void showContacts(List<Contact>
contacts) {
System.out.println("\n--- Address Book ---");
for (Contact c : contacts) {
System.out.println(c);
}
}
public void showMessage(String message) {
System.out.println(message);
}
}
