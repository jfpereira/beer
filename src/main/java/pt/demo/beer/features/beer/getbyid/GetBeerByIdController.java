package pt.demo.beer.features.beer.getbyid;

import lombok.RequiredArgsConstructor;
import pt.demo.beer.records.BeerResponseRecord;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller responsible for handling requests to retrieve a specific beer by its ID.
 * <p>
 * Provides an endpoint to fetch detailed information about a single beer.
 */
@RestController
@RequiredArgsConstructor
public class GetBeerByIdController {

    private final GetBeerByIdService getBeerByIdService;

    @GetMapping("/beer/{idBeer}")
    public ResponseEntity<BeerResponseRecord> getBeer(@PathVariable Integer idBeer) {
        return getBeerByIdService.getBeerById(idBeer);
    }
}
