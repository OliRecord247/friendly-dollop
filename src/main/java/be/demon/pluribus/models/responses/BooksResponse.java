package be.demon.pluribus.models.responses;

import be.demon.pluribus.models.Book;

import java.util.List;

public record BooksResponse(List<BookResponse> items) {
    public static BooksResponse fromEntities(List<Book> books) {
        List<BookResponse> items = books.stream()
                .map(b -> new BookResponse(b.getId(), b.getTitle(), b.getAuthor(),
                        b.getRatings().stream()
                                .map(r -> new RateResponse(r.getId(), r.getScore(), r.getComment()))
                                .toList()))
                .toList();

        return new BooksResponse(items);
    }
}
