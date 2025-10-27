import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    public void setup() {
        service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    public void testAddContact() {
        assertTrue(service.addContact(new Contact("002", "Jane", "Smith", "0987654321", "456 Park Ave")));
        assertFalse(service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main St")));
    }

    @Test
    public void testDeleteContact() {
        assertTrue(service.deleteContact("001"));
        assertFalse(service.deleteContact("999"));
    }

    @Test
    public void testUpdateContactInfo() {
        assertTrue(service.updateFirstName("001", "Johnny"));
        assertEquals("Johnny", service.getContact("001").getFirstName());

        assertTrue(service.updatePhone("001", "1112223333"));
        assertEquals("1112223333", service.getContact("001").getPhone());
    }

    @Test
    public void testGetContact() {
        Contact contact = service.getContact("001");
        assertNotNull(contact);
        assertEquals("John", contact.getFirstName());
    }
}
