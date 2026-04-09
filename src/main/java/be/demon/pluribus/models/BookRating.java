package be.demon.pluribus.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class BookRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int score;
    private String Comment;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "book_id")
    private Book book;

    public BookRating() {}

    public BookRating(int score, String Comment) {
        this.score = score;
        this.Comment = Comment;
    }
}
