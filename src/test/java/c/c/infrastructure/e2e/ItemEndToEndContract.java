package c.c.infrastructure.e2e;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Transactional
@SpringBootTest
@AutoConfigureMockMvc
abstract class ItemEndToEndContract {

    @Autowired
    MockMvc mockMvc;

    @Test
    void crud() throws Exception {
        mockMvc.perform(post("/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id": 10, "name": "Phone"}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/items/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Phone"));

        mockMvc.perform(put("/items/10").param("name", "Laptop"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/items"))
                .andExpect(jsonPath("$.length()").value(4));

        mockMvc.perform(delete("/items/10"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/items"))
                .andExpect(jsonPath("$.length()").value(3));
    }
}
