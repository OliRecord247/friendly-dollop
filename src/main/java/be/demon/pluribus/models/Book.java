package be.demon.pluribus.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String publisher;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BookRating> ratings = new ArrayList<>();

    public Book() {
    }

    public Book(String title, String author, String publisher) {
        this.publisher = publisher;
        this.author = author;
        this.title = title;
    }

    @Override
    public String toString() {
        return String.format("%s by %s, Publisher: %s", title, author, publisher);
    }
}
