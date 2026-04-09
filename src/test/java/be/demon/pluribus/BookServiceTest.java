package be.demon.pluribus;

import be.demon.pluribus.models.Book;
import be.demon.pluribus.repositories.BookRepository;
import be.demon.pluribus.services.BookService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void contextLoads() {
        Book book = new Book("Java 101", "Oliver", "self");
        when(bookRepository.findAllWithRatings()).thenReturn(List.of(book));

        List<Book> result = bookService.getAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Java 101");
        verify(bookRepository, times(1)).findAllWithRatings();
    }
}
