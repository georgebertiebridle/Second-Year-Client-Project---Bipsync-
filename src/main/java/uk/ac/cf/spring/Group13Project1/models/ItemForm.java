package uk.ac.cf.spring.Group13Project1.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ItemForm {

    private List<Item> itemList = new ArrayList<>();

    public ItemForm() {
        //
    }

}
