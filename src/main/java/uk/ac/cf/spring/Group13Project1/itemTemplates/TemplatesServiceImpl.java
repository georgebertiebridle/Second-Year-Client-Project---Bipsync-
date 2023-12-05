package uk.ac.cf.spring.Group13Project1.itemTemplates;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.itemTemplates.templatesRepository;
import uk.ac.cf.spring.Group13Project1.models.Template;

@Service
public class TemplatesServiceImpl implements TemplatesService{

    @Autowired
    templatesRepository templatesRepository;

    public Template saveTemplate(Template template) { return templatesRepository.saveTemplate(template); }
    public Template getTemplateById(Long templateId) { return templatesRepository.getTemplateById(templateId); }

}
