package pt.demo.beer.features.beer.createbeer;

import lombok.RequiredArgsConstructor;
import pt.demo.beer.records.BeerRequestRecord;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller responsible for handling HTTP requests related to beer creation.
 * <p>
 * Exposes an endpoint to create a new beer record in the system.
 */
@RestController
@RequiredArgsConstructor
public class CreateBeerController {

    private final CreateBeerService createBeerService;

    @PostMapping("/beer")
    public ResponseEntity<Integer> createBeer(@RequestBody BeerRequestRecord beerRequestRecord) {
        return createBeerService.createBeer(beerRequestRecord);
    }
}
