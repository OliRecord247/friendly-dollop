package be.demon.pluribus.controllers;

import be.demon.pluribus.models.requests.RateBookRequest;
import be.demon.pluribus.services.RateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
public class RatingController {
    private final RateService service;

    public RatingController(RateService service) {
        this.service = service;
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> createRating(@PathVariable long id, @RequestBody RateBookRequest request){
        service.addRatingToBook(id, request.toEntity());

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
