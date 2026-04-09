package be.demon.pluribus.services;


import be.demon.pluribus.models.Book;
import be.demon.pluribus.models.BookRating;
import be.demon.pluribus.repositories.BookRatingRepository;
import be.demon.pluribus.repositories.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class RateService {

    private final BookRepository bookRepository;
    private final BookRatingRepository ratingRepository;

    public RateService(BookRepository bookRepository,BookRatingRepository ratingRepository) {
        this.bookRepository = bookRepository;
        this.ratingRepository = ratingRepository;
    }

    public void addRatingToBook(long bookId, BookRating rating) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        rating.setBook(book);

        ratingRepository.save(rating);
    }
}
