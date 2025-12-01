package ca.sheridancollege.ejokirhe.repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import ca.sheridancollege.ejokirhe.beans.Phone;

@Repository
public class PhoneRepositoryImpl implements PhoneRepository {
    private final CopyOnWriteArrayList<Phone> phoneList = new CopyOnWriteArrayList<>();

    @Override
    public void addPhone(Phone phone) {
        phoneList.add(phone);
    }

    @Override
    public List<Phone> getAllPhones() {
        return new ArrayList<>(phoneList);
    }

    @Override
    public List<Phone> searchByCategory(String category) {
        if (category == null || category.equalsIgnoreCase("None")) {
            return getAllPhones();
        }
        return phoneList.stream()
                .filter(phone -> phone.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    @Override
    public Phone getPhoneById(int id) {
        return phoneList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void updatePhone(int id, Phone updatedPhone) {
        Phone existing = getPhoneById(id);
        if (existing != null) {
            existing.setPhone(updatedPhone.getPhone());
            existing.setModel(updatedPhone.getModel());
            existing.setPrice(updatedPhone.getPrice());
            existing.setCategory(updatedPhone.getCategory());
        }
    }

    @Override
    public void deletePhone(int id) {
        phoneList.removeIf(phone -> phone.getId() == id);
    }

}
