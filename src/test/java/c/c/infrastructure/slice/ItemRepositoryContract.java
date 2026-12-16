package c.c.infrastructure.slice;

import c.c.infrastructure.ItemRepository;
import c.c.model.Item;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@JdbcTest
@Import(ItemRepository.class)
abstract class ItemRepositoryContract {

    @Autowired
    ItemRepository repository;

    @Test
    void findById() {
        Item item = repository.findById(1);

        assertEquals(1, item.id());
        assertEquals("Item 1", item.name());
    }

    @Test
    void findAll() {
        List<Item> items = repository.findAll();

        assertEquals(3, items.size());
    }

    @Test
    void insert() {
        Item item = new Item(10, "Phone");

        repository.insert(item);

        Item result = repository.findById(10);

        assertEquals(item, result);
    }

    @Test
    void edit() {
        repository.insert(new Item(10, "Phone"));

        repository.edit(new Item(10, "Laptop"));

        Item result = repository.findById(10);

        assertEquals("Laptop", result.name());
    }

    @Test
    void delete() {
        repository.insert(new Item(10, "Phone"));

        repository.delete(10);

        assertThrows(
                NoSuchElementException.class,
                () -> repository.findById(10)
        );
    }
}
