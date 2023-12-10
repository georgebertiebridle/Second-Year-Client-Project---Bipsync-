package uk.ac.cf.spring.Group13Project1.Repositories.itemTemplates;

import uk.ac.cf.spring.Group13Project1.models.Template;

public interface templatesRepository {

    Template saveTemplate(Template template);
    Template getTemplateById(String templateId);
    Template updateTemplate(Template template);

}
