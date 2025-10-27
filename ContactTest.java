import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testContactCreation() {
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    public void testSetters() {
        Contact contact = new Contact("002", "Jane", "Doe", "0987654321", "456 Park Ave");
        contact.setFirstName("Janet");
        contact.setLastName("Smith");
        contact.setPhone("1112223333");
        contact.setAddress("789 Elm St");
        assertEquals("Janet", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1112223333", contact.getPhone());
        assertEquals("789 Elm St", contact.getAddress());
    }

    @Test
    public void testInvalidContact() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "John", "Doe", "1234567890", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("001", null, "Doe", "1234567890", "Address"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("001", "John", "Doe", "123", "Address"));
    }
}
