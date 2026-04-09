package be.demon.pluribus.models.responses;

import be.demon.pluribus.models.Book;

import java.util.List;

public record BookResponse(long id, String title, String author, List<RateResponse> rates) {
    public static BookResponse fromEntity(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getRatings().stream()
                        .map(rate -> new RateResponse(rate.getId(), rate.getScore(), rate.getComment()))
                        .toList()
        );
    }
}
