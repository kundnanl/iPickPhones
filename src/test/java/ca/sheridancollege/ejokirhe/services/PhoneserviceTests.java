package ca.sheridancollege.ejokirhe.services;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ca.sheridancollege.ejokirhe.beans.Phone;

@SpringBootTest
class PhoneServiceTests {

    @Autowired
    private PhoneService phoneService;

    @Test
    void testAddPhone() {
        Phone phone = new Phone();
        phone.setPhone("Samsung");
        phone.setModel("S24");
        phone.setPrice(1099.99);
        phone.setCategory("Flagship");

        phoneService.addPhone(phone);

        assertTrue(phoneService.getAllPhones().size() > 0);
    }

    @Test
    void testUpdatePhone() {
        Phone phone = new Phone();
        phone.setPhone("Google");
        phone.setModel("Pixel 8");
        phone.setPrice(899.99);
        phone.setCategory("Mid-range");

        phoneService.addPhone(phone);

        int id = phone.getId();
        phone.setPrice(799.99);

        phoneService.updatePhone(id, phone);
        Phone updated = phoneService.getPhoneById(id);

        assertEquals(799.99, updated.getPrice());
    }

    @Test
    void testDeletePhone() {
        Phone phone = new Phone();
        phone.setPhone("Nokia");
        phone.setModel("3310");
        phone.setPrice(49.99);
        phone.setCategory("Budget");

        phoneService.addPhone(phone);
        int id = phone.getId();

        phoneService.deletePhone(id);

        assertNull(phoneService.getPhoneById(id));
    }
}
