package ca.sheridancollege.ejokirhe.repositories;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ca.sheridancollege.ejokirhe.beans.Phone;

@SpringBootTest
class PhoneRepositoryTests {

    @Autowired
    private PhoneRepository phoneRepository;

    @BeforeEach
    void resetData() {
        // Ensure repository starts clean each time
        phoneRepository.getAllPhones().forEach(p -> phoneRepository.deletePhone(p.getId()));
    }

    private Phone phone(String brand, String model, double price, String category) {
        Phone p = new Phone();
        p.setPhone(brand);
        p.setModel(model);
        p.setPrice(price);
        p.setCategory(category);
        return p;
    }

    @Test
    void testAddPhoneStoresObjectCorrectly() {
        Phone p = phone("Apple", "iPhone 13", 999.99, "Flagship");
        phoneRepository.addPhone(p);

        List<Phone> all = phoneRepository.getAllPhones();
        assertEquals(1, all.size());
        assertEquals("Apple", all.get(0).getPhone());
        assertEquals("iPhone 13", all.get(0).getModel());
        assertEquals(999.99, all.get(0).getPrice());
    }

    @Test
    void testGetPhoneByIdReturnsCorrectPhone() {
        Phone p = phone("Samsung", "S22", 899.99, "Flagship");

        phoneRepository.addPhone(p);
        int id = p.getId(); // Must test usage of ID

        Phone result = phoneRepository.getPhoneById(id);
        assertNotNull(result);
        assertEquals("Samsung", result.getPhone());
    }

    @Test
    void testSearchByCategoryExactMatch() {
        Phone p = phone("Motorola", "G Power", 199.99, "Budget");
        phoneRepository.addPhone(p);

        List<Phone> results = phoneRepository.searchByCategory("Budget");
        assertEquals(1, results.size());
    }

    @Test
    void testSearchByCategoryCaseInsensitive() {
        Phone p = phone("LG", "Wing", 799.99, "Mid-range");
        phoneRepository.addPhone(p);

        List<Phone> results = phoneRepository.searchByCategory("mID-RanGE");
        assertEquals(1, results.size());
    }

    @Test
    void testSearchByCategoryReturnsAllWhenNull() {
        phoneRepository.addPhone(phone("A", "1", 1.0, "X"));
        phoneRepository.addPhone(phone("B", "2", 2.0, "Y"));

        List<Phone> results = phoneRepository.searchByCategory(null);
        assertEquals(2, results.size());
    }

    @Test
    void testSearchByCategoryReturnsAllWhenNone() {
        phoneRepository.addPhone(phone("A", "1", 1.0, "X"));
        phoneRepository.addPhone(phone("B", "2", 2.0, "Y"));

        List<Phone> results = phoneRepository.searchByCategory("None");
        assertEquals(2, results.size());
    }

    @Test
    void testSearchByCategoryNoMatches() {
        phoneRepository.addPhone(phone("A", "1", 1.0, "X"));

        List<Phone> results = phoneRepository.searchByCategory("DoesNotExist");
        assertTrue(results.isEmpty());
    }

    @Test
    void testUpdatePhoneChangesFields() {
        Phone p = phone("Google", "Pixel 6", 599.99, "Flagship");
        phoneRepository.addPhone(p);
        int id = p.getId();

        Phone updated = phone("Google", "Pixel 7", 699.99, "Flagship");
        phoneRepository.updatePhone(id, updated);

        Phone result = phoneRepository.getPhoneById(id);

        assertEquals("Google", result.getPhone());
        assertEquals("Pixel 7", result.getModel());
        assertEquals(699.99, result.getPrice());
    }

    @Test
    void testUpdatePhoneNonExistentDoesNothing() {
        Phone updated = phone("X", "Y", 1.0, "Z");
        phoneRepository.updatePhone(9999, updated);

        // Should stay empty
        assertTrue(phoneRepository.getAllPhones().isEmpty());
    }

    @Test
    void testDeletePhoneRemovesEntry() {
        Phone p = phone("Nokia", "3310", 49.99, "Budget");
        phoneRepository.addPhone(p);
        int id = p.getId();

        phoneRepository.deletePhone(id);

        assertNull(phoneRepository.getPhoneById(id));
        assertTrue(phoneRepository.getAllPhones().isEmpty());
    }

    @Test
    void testDeletePhoneNonExistentDoesNothing() {
        phoneRepository.addPhone(phone("A", "1", 1.0, "X"));

        phoneRepository.deletePhone(9999); // Should not crash

        assertEquals(1, phoneRepository.getAllPhones().size());
    }
}
