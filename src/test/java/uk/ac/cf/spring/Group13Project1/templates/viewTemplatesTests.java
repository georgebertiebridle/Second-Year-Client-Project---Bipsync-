package uk.ac.cf.spring.Group13Project1.templates;

import jakarta.servlet.Filter;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import uk.ac.cf.spring.Group13Project1.Repositories.itemTemplates.TemplatesRepository;
import uk.ac.cf.spring.Group13Project1.models.Template;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class viewTemplatesTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TemplatesRepository templatesRepository;

    @Test
    @WithMockUser(roles = "admin")
    public void templateSaveShouldStoreIdAndName() throws Exception {

        Template template = new Template();
        template.setTemplateName("testTemplateSave");
        Template templateResult = templatesRepository.saveTemplate(template);

        assertNotNull(templateResult.getTemplateId());
        assertEquals("testTemplateSave", templateResult.getTemplateName());
    }

    @Test
    @WithMockUser(roles = "admin")
    public void shouldBeAblePostToChecklist() throws Exception {
        mvc.perform(post("/templates/create")
                        .param("templateName", "testTemplate")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/templates"))
                .andDo(print());
    }

}
