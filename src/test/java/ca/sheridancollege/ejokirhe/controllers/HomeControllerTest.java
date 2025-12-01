package ca.sheridancollege.ejokirhe.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import ca.sheridancollege.ejokirhe.beans.Phone;
import ca.sheridancollege.ejokirhe.services.PhoneService;

import static org.mockito.Mockito.*;

@WebMvcTest(HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PhoneService phoneService;

    // Utility dummy phone
    private Phone samplePhone() {
        Phone p = new Phone();
        p.setId(1);
        p.setPhone("Samsung");
        p.setModel("S24");
        p.setCategory("Flagship");
        p.setPrice(1099.99);
        return p;
    }

    @Test
    void testHomePage() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("home"));
    }

    @Test
    void testAddPhoneForm() throws Exception {
        when(phoneService.getAllPhones()).thenReturn(Arrays.asList(samplePhone()));

        mockMvc.perform(get("/addPhone"))
            .andExpect(status().isOk())
            .andExpect(model().attributeExists("phone"))
            .andExpect(model().attributeExists("phones"))
            .andExpect(view().name("addPhone"));
    }

    @Test
    void testAddPhoneSubmit() throws Exception {
        Phone phone = samplePhone();

        // After saving, the controller reloads all phones
        when(phoneService.getAllPhones()).thenReturn(Arrays.asList(phone));

        mockMvc.perform(post("/addPhone")
                .param("phone", phone.getPhone())
                .param("model", phone.getModel())
                .param("category", phone.getCategory())
                .param("price", String.valueOf(phone.getPrice())))
            .andExpect(status().isOk())
            .andExpect(model().attributeExists("phones"))
            .andExpect(view().name("addPhone"));

        verify(phoneService, times(1)).addPhone(any(Phone.class));
    }

    @Test
    void testListPhones() throws Exception {
        when(phoneService.getAllPhones()).thenReturn(Arrays.asList(samplePhone()));

        mockMvc.perform(get("/listPhones"))
            .andExpect(status().isOk())
            .andExpect(model().attributeExists("phones"))
            .andExpect(view().name("listPhones"));
    }

    @Test
    void testSearchPhones() throws Exception {
        when(phoneService.searchByCategory("Flagship"))
                .thenReturn(Arrays.asList(samplePhone()));

        mockMvc.perform(get("/searchPhones").param("category", "Flagship"))
            .andExpect(status().isOk())
            .andExpect(model().attributeExists("phones"))
            .andExpect(view().name("searchPhones"));
    }

    @Test
    void testEditPhone() throws Exception {
        when(phoneService.getPhoneById(1)).thenReturn(samplePhone());

        mockMvc.perform(get("/editPhone").param("id", "1"))
            .andExpect(status().isOk())
            .andExpect(model().attributeExists("phone"))
            .andExpect(view().name("editPhone"));
    }

    @Test
    void testSubmitEdit() throws Exception {
        Phone phone = samplePhone();

        mockMvc.perform(post("/editPhone")
                .param("id", "1")
                .param("phone", phone.getPhone())
                .param("model", phone.getModel())
                .param("category", phone.getCategory())
                .param("price", String.valueOf(phone.getPrice())))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/listPhones"));

        verify(phoneService, times(1))
            .updatePhone(eq(1), any(Phone.class));
    }

    @Test
    void testDeletePhone() throws Exception {
        mockMvc.perform(get("/deletePhone").param("id", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/listPhones"));

        verify(phoneService, times(1)).deletePhone(1);
    }
}
