package be.demon.pluribus;

import be.demon.pluribus.controllers.LibraryController;
import be.demon.pluribus.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LibraryController.class) // Gebruik LibraryController!
class LibraryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean // of @MockBean afhankelijk van je versie
    private BookService bookService;

    @Test
    void findAll_ShouldReturnOk() throws Exception {
        mockMvc.perform(get("/books")) // Zorg dat dit exact matcht met @RequestMapping
                .andExpect(status().isOk());
    }
}
