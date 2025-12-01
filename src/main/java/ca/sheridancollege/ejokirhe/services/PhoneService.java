package ca.sheridancollege.ejokirhe.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.sheridancollege.ejokirhe.beans.Phone;
import ca.sheridancollege.ejokirhe.repositories.PhoneRepository;

@Service
public class PhoneService {

    private final PhoneRepository phoneRepository;

    public PhoneService(PhoneRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    public List<Phone> getAllPhones() {
        return phoneRepository.getAllPhones();
    }

    public void addPhone(Phone phone) {
        phoneRepository.addPhone(phone);
    }

    public Phone getPhoneById(int id) {
        return phoneRepository.getPhoneById(id);
    }

    public void updatePhone(int id, Phone updatedPhone) {
        phoneRepository.updatePhone(id, updatedPhone);
    }

    public void deletePhone(int id) {
        phoneRepository.deletePhone(id);
    }

    public List<Phone> searchByCategory(String category) {
        return phoneRepository.searchByCategory(category);
    }
}
