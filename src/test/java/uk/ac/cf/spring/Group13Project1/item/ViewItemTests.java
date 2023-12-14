package uk.ac.cf.spring.Group13Project1.item;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import uk.ac.cf.spring.Group13Project1.employees.EmployeeService;
import uk.ac.cf.spring.Group13Project1.items.ItemController;
import uk.ac.cf.spring.Group13Project1.items.ItemService;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.sql.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ViewItemTests {

    @Mock
    private ItemService itemService;

    @Mock
    private EmployeeService employeeService;


    @Autowired
    private MockMvc mvc;

    @InjectMocks
    private ItemController itemController;

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void testViewItemDetails() throws Exception {
        // Mock employee data
        Long itemId = 1L;
        Date dueDate = Date.valueOf("2023-06-01");

        Item mockItem = new Item (itemId, "Sign Contract", "Review and sign the new client contract", dueDate, false, "1", 1L);

        when(itemService.getItemById(itemId)).thenReturn(mockItem);

        mvc.perform(MockMvcRequestBuilders.get("/items/{id}", itemId))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("item"))
                .andExpect(MockMvcResultMatchers.view().name("items/viewItem"))
                .andExpect(MockMvcResultMatchers.model().attribute("item", mockItem));
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    public void testUpdateItem() throws Exception {
        // Mock item data
        Item item = new Item();
        item.setId(1L); // Set other properties as needed

        // Mock the behavior of the itemService
        doNothing().when(itemService).updateItem(any(Item.class));

        // Perform the request and assert the response
        mvc.perform(MockMvcRequestBuilders.post("/items/update")
                        .flashAttr("item", item))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.view().name("redirect:/employees/{ownerId}/checklist"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("message"));

        // Verify that the updateItem method in itemService was called with the correct item
        verify(itemService, times(1)).updateItem(eq(item));

        // Add more assertions as needed
    }


    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    public void testUpdateItemTitle(){
        //Given a candidate has two references
        Date dueDate = Date.valueOf("2023-06-01");
        Item item = new Item (1L, "Sign Contract", "Review and sign the new client contract", dueDate, false, "1", 1L);

        given(itemService.getItemById(1L)).willReturn(item);

        //Mock database edit
        item.setTitle("Contract Signed");

        assertEquals(item.getTitle(), "Contract Signed");
        System.out.println("Item: " + item);
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    public void testAddItem(){
        //Given a candidate has two references
        Date dueDate = Date.valueOf("2023-06-01");
        Item item = new Item (8L, "Test Item", "Writing Tests", dueDate, false, "1", 1L);

        given(employeeService.save(item)).willReturn(item);

        //Mock adding item to database
        String expectedString = "Item{id=8, title='Test Item', description='Writing Tests', dueDate=2023-06-01, isComplete=false, ownerId='1', contactsId=1}";
        assertEquals(expectedString, item.toString());
        System.out.println("Item: " + item);
    }
}
