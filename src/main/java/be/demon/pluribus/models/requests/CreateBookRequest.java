package be.demon.pluribus.models.requests;

import be.demon.pluribus.models.Book;
import jakarta.validation.constraints.NotBlank;

public record CreateBookRequest(
        @NotBlank String title,
        @NotBlank String author,
        String publisher) {

    public Book toEntity() {
        return new Book(title, author, publisher);
    }
}
