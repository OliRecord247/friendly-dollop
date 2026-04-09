package be.demon.pluribus.services;

import be.demon.pluribus.models.Book;
import be.demon.pluribus.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public List<Book> getAll(){
        return this.repository.findAllWithRatings();
    }

    public Book getById(long id){
        return this.repository.findById(id).orElse(null);
    }

    public Book create(Book book) {
        return repository.save(book);
    }

    public Book update(long id, Book book) {
        Book updatedBook = repository.findById(id).orElseThrow();
        updatedBook.setTitle(book.getTitle());
        updatedBook.setAuthor(book.getAuthor());
        updatedBook.setPublisher(book.getPublisher());
        return repository.save(updatedBook);
    }

    public void remove(long id) {
        repository.deleteById(id);
    }
}
