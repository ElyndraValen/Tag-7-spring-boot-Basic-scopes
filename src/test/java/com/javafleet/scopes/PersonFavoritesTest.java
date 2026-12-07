package com.javafleet.scopes;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.MockMvcPrint;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc(print = MockMvcPrint.NONE) // Print würde den Session-Proxy im Model außerhalb des Requests ansprechen
class PersonFavoritesTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void favoritesBelongToTheSession() throws Exception {
        MockHttpSession chrome = new MockHttpSession();
        MockHttpSession firefox = new MockHttpSession();

        mvc.perform(post("/persons/favorite/add").param("personId", "1").session(chrome))
                .andExpect(status().is3xxRedirection());
        mvc.perform(post("/persons/favorite/add").param("personId", "3").session(chrome))
                .andExpect(status().is3xxRedirection());

        mvc.perform(get("/persons").session(chrome)).andExpect(model().attribute("favoriteCount", 2));
        mvc.perform(get("/persons").session(firefox)).andExpect(model().attribute("favoriteCount", 0));
    }

    @Test
    void statsPageRenders() throws Exception {
        mvc.perform(get("/admin/stats")).andExpect(status().isOk())
                .andExpect(content().string(containsString("Requests gesamt")));
    }
}
