package pt.demo.beer.features.beer.deletebeer;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller responsible for handling beer deletion requests.
 * <p>
 * Provides an endpoint to delete a beer by its unique identifier.
 */
@RestController
@RequiredArgsConstructor
public class DeleteBeerController {

    private final DeleteBeerService deleteBeerService;

    @DeleteMapping("/beer/{idBeer}")
    public ResponseEntity<Integer> deleteBeerById(@PathVariable @NonNull Integer idBeer) {
        return deleteBeerService.deleteBeerById(idBeer);
    }
}
