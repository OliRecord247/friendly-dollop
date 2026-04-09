package be.demon.pluribus.models.requests;

import be.demon.pluribus.models.BookRating;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record RateBookRequest(
        @Min(1) int score,
        @NotBlank String comment
) {
    public BookRating toEntity() {
        return new BookRating(score, comment);
    }
}
