package ca.sheridancollege.ejokirhe.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.ejokirhe.beans.Phone;
import ca.sheridancollege.ejokirhe.repositories.PhoneRepository;
import ca.sheridancollege.ejokirhe.repositories.PhoneRepositoryImpl;
import ca.sheridancollege.ejokirhe.services.PhoneService;

@Controller
public class HomeController {

 
    private final PhoneService phoneService;
    
    public HomeController(PhoneService phoneService) {
        
        this.phoneService = phoneService;
    }
    
    @GetMapping("/")
    public String home() {
        return "home"; 
    }

    @GetMapping("/addPhone")
    public String addPhoneForm(Model model) {
        model.addAttribute("phone", new Phone());
        model.addAttribute("phones", phoneService.getAllPhones());  // <-- Add this
        return "addPhone"; 
    }

    @PostMapping("/addPhone")
    public String addPhoneSubmit(Model model, @ModelAttribute Phone phone) {
        phoneService.addPhone(phone);
        model.addAttribute("phone", new Phone()); 
        model.addAttribute("phones", phoneService.getAllPhones());  // <-- And add this again
        return "addPhone"; 
    }

    @GetMapping("/listPhones")
    public String listPhones(Model model) {
        model.addAttribute("phones", phoneService.getAllPhones());
        return "listPhones";
    }

    @GetMapping("/searchPhones")
    public String searchPhones(String category, Model model) {
        model.addAttribute("phones", phoneService.searchByCategory(category));
        return "searchPhones";
    }
    
    @GetMapping("/editPhone")
    public String editPhone(@RequestParam int id, Model model) {
        model.addAttribute("phone", phoneService.getPhoneById(id));
        return "editPhone";
    }

    @PostMapping("/editPhone")
    public String submitEdit(@ModelAttribute Phone phone) {
        phoneService.updatePhone(phone.getId(), phone);
        return "redirect:/listPhones";
    }

    @GetMapping("/deletePhone")
    public String deletePhone(@RequestParam int id) {
        phoneService.deletePhone(id);
        return "redirect:/listPhones";
    }

}
