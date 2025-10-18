package pt.demo.beer.features.beer.getall;

import lombok.RequiredArgsConstructor;
import pt.demo.beer.records.BeerResponseRecord;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller responsible for handling requests to retrieve all beers.
 * <p>
 * Provides an endpoint to fetch a list of all available beers from the system.
 */
@RestController
@RequiredArgsConstructor
public class GetAllBeersController {

    private final GetAllBeerService getAllBeerService;

    @GetMapping("/beer")
    public ResponseEntity<List<BeerResponseRecord>> getAllBeers() {
        return getAllBeerService.getAllBeers();
    }
}
