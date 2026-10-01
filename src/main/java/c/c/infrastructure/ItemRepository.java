package c.c.infrastructure;

import c.c.model.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ItemRepository {

    private final JdbcClient client;

    public Item findById(int id) {
        String sql = "select * from items where id = :id";
        return client.sql(sql)
                .param("id", id)
                .query(Item.class)
                .optional()
                .orElseThrow();
    }

    public List<Item> findAll() {
        String sql = "select * from items";
        return client.sql(sql).query(Item.class).list();
    }

    public void insert(Item item) {
        String sql = "insert into items (id, name) values (:id, :name)";
        client.sql(sql).paramSource(item).update();
    }

    public void edit(Item item) {
        String sql = "update items set name = :name where id = :id";
        client.sql(sql).paramSource(item).update();
    }

    public void delete(int id) {
        String sql = "delete from items where id = :id";
        client.sql(sql).param("id", id).update();
    }
}