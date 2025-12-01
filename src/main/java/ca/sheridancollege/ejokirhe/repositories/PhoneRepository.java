package ca.sheridancollege.ejokirhe.repositories;

import java.util.List;

import ca.sheridancollege.ejokirhe.beans.Phone;

public interface PhoneRepository {
    void addPhone(Phone phone);
    List<Phone> getAllPhones();
    Phone getPhoneById(int id);
    void updatePhone(int id, Phone updatedPhone);
    void deletePhone(int id);
    List<Phone> searchByCategory(String category);
}
