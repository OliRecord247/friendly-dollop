package be.demon.pluribus.controllers;

import be.demon.pluribus.models.Book;
import be.demon.pluribus.models.responses.BookResponse;
import be.demon.pluribus.models.responses.BooksResponse;
import be.demon.pluribus.models.requests.CreateBookRequest;
import be.demon.pluribus.models.requests.UpdateBookRequest;
import be.demon.pluribus.services.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class LibraryController {

    private final BookService service;

    public LibraryController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public BooksResponse findAll() {
        System.out.println(service.getAll());
        return BooksResponse.fromEntities(service.getAll());
    }

    @GetMapping("/{id}")
    public BookResponse findById(@PathVariable long id) {
        return BookResponse.fromEntity(service.getById(id));
    }

    @PostMapping
    public Book Create(@Valid @RequestBody CreateBookRequest request) {
        return service.create(request.toEntity());
    }

    @PutMapping("/{id}")
    public Book Update(@PathVariable long id, @Valid @RequestBody UpdateBookRequest request) {
        return service.update(id, request.toEntity());
    }

    @DeleteMapping("/{id}")
    public void Delete(@PathVariable long id) {
        service.remove(id);
    }
}
