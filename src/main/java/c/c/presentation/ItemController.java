package c.c.presentation;

import c.c.infrastructure.ItemRepository;
import c.c.model.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemRepository repository;

    @GetMapping("/{id}")
    public Item findById(@PathVariable int id) {
        return repository.findById(id);
    }

    @GetMapping
    public List<Item> findAll() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void insert(@RequestBody Item item) {
        repository.insert(item);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void edit(
            @PathVariable int id,
            @RequestParam String name
    ) {
        repository.edit(new Item(id, name));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        repository.delete(id);
    }
}