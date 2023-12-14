package uk.ac.cf.spring.Group13Project1.checklist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class checklistTests {

    @Autowired
    private MockMvc mvc;

    @Test
    @WithMockUser(roles = "admin")
    public void titleCardShouldPullCorrectInfo() throws Exception {

        MvcResult result = mvc
                .perform(get("/employees/{id}/checklist", 1L))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("<h2>John Doe</h2>"));
        assertTrue(content.contains("<span>Manager</span>"));
        assertTrue(content.contains("<span>2023-01-01</span>"));
        assertTrue(content.contains("<a type=\"button\" class=\"btn btn-warning float-end\" href=\"../../employees/1/update\">Edit</a>"));
    }

}
