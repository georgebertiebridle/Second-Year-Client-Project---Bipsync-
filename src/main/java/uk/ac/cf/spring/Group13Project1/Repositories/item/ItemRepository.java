package uk.ac.cf.spring.Group13Project1.Repositories.item;

import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

public interface ItemRepository {

    Item getItemById(Long id);
    List<Item> getItems();

    List<Item> getItemsByEmployee(Long employeeId);

    Item saveItem(Item item);
    void updateItem(Item item);
    void deleteItemById(Long id);

}
