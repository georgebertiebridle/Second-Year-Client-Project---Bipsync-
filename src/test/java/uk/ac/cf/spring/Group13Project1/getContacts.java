package uk.ac.cf.spring.Group13Project1.contacts.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import uk.ac.cf.spring.Group13Project1.Repositories.contact.ContactRepository;
import uk.ac.cf.spring.Group13Project1.contact.ContactController;
import uk.ac.cf.spring.Group13Project1.contact.ContactService;
import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.ContactForm;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static java.nio.file.Paths.get;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.http.RequestEntity.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.SharedHttpSessionConfigurer.sharedHttpSession;

@WebMvcTest(ContactController.class)
@AutoConfigureMockMvc(addFilters = false)
public class getContacts {

    @Autowired
    private MockMvc mvc;
    @MockBean
    private ContactService contactService;
    @MockBean
    private ContactRepository contactRepository;

    @Autowired
    private WebApplicationContext webApplicationContext;
    @BeforeEach
    public void setup(WebApplicationContext webApplicationContext) {
        mvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .build();
    }

//    @Test
//    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
//    public void testAddEmployee(){
//        Contact mockContact = new Contact(8L, "Adam Smith", "Developer", "peter.griffin@test.com",000L);
//
//        given(contactService.save(mockContact)).willReturn(mockContact);
//
//        //Mock adding item to database
//        String expectedString = "Contact{id=8, name='Adam Smith', role='Developer', email=adam@test.com', phone_number=000L}";
//        assertEquals(expectedString, mockContact.toString());
//        System.out.println("Contact: " + mockContact);
//    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    public void testUpdateContactName(){
        Contact mockContact = new Contact(5L, "John Doe", "Manager", "john.doe@example.com",000L);

        given(contactService.getContactByID(5L)).willReturn(mockContact);

        //Mock database edit
        mockContact.setName("Adam Smith");

        assertEquals(mockContact.getName(), "Adam Smith");
        System.out.println("Contact: " + contactService);
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void addContactTest() throws Exception {

        mvc.perform(MockMvcRequestBuilders.post("/contacts/create")
                        .param("name", "test")
                        .param("role", "IT Support")
                        .param("email", "test@test.com")
                        .param("phone_number","000")
                        .with(csrf()))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andDo(print());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void updateEmployeeTest() throws Exception {
        Long employeeId = 1L;

        Contact updatedContact = new Contact(employeeId, "John Doe", "Manager", "john.doe@example.com", 000L);

        updatedContact.setName("Updated Name");

        mvc.perform(MockMvcRequestBuilders.post("/contacts")
                        .flashAttr("updatedContact", updatedContact)
                        .with(csrf()))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andDo(print());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void testGetContactsPage() throws Exception {

        MvcResult result = mvc
                .perform((RequestBuilder) get("/contacts/create"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

    }

}
