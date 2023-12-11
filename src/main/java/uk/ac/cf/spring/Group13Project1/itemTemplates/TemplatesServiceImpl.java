package uk.ac.cf.spring.Group13Project1.itemTemplates;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.item.ItemRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.itemTemplates.TemplatesRepository;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.Template;

import java.util.List;

@Service
public class TemplatesServiceImpl implements TemplatesService{

    @Autowired
    TemplatesRepository templatesRepository;

    @Autowired
    ItemRepository itemRepository;

    public Template saveTemplate(Template template) { return templatesRepository.saveTemplate(template); }
    public Template getTemplateById(String templateId) { return templatesRepository.getTemplateById(templateId); }
    public Template updateTemplate(Template template) { return templatesRepository.updateTemplate(template); }
    public List<Template> getTemplates() { return templatesRepository.getTemplates(); };

    public List<Item> getItemsByOwner(String ownerId) { return itemRepository.getItemsByEmployee(ownerId); }

}
