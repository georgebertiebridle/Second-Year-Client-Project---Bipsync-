//package uk.ac.cf.spring.Group13Project1;
//
//import controller.TodoFormController;
//import controller.TodoItemService;
//import models.TodoItem;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//
//import java.util.Optional;
//
//import static org.mockito.Mockito.when;
//
//@WebMvcTest(TodoFormController.class)
//public class TodoFormControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private TodoItemService todoItemService;
//
//    @Test
//    public void testShowCreateForm() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get("/create-todo"))
//                .andExpect(MockMvcResultMatchers.status().isOk())
//                .andExpect(MockMvcResultMatchers.view().name("new-todo-item"));
//    }
//
//    @Test
//    public void testCreateTodoItem() throws Exception {
//        TodoItem todoItem = new TodoItem();
//        todoItem.setDescription("Test Todo");
//        todoItem.setIsComplete(false);
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/todo")
//                        .flashAttr("todoItem", todoItem))
//                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
//                .andExpect(MockMvcResultMatchers.redirectedUrl("/"));  // Make sure this URL is correct
//
//    }
//
//    @Test
//    public void testDeleteTodoItem() throws Exception {
//        Long todoItemId = 1L;
//
//        mockMvc.perform(MockMvcRequestBuilders.get("/delete/{id}", todoItemId))
//                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
//                .andExpect(MockMvcResultMatchers.redirectedUrl("/"));
//
//
//    }
//
//    }
//
//
//
