package uk.ac.cf.spring.Group13Project1.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TemplateWrapper {

    public TemplateWrapper() {}

    private Template template;
    private List<Item> itemList = new ArrayList<>();

}
