package uk.ac.cf.spring.Group13Project1.itemTemplates;

import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.Template;

import java.util.List;

public interface TemplatesService {

    Template saveTemplate(Template template);
    Template getTemplateById(String templateId);

    List<Item> getItemsByOwner(String ownerId);

}
