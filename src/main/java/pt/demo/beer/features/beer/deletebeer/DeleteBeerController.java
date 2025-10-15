package pt.demo.beer.features.beer.deletebeer;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class DeleteBeerController {

    private final DeleteBeerService deleteBeerService;

    @DeleteMapping("/beer/{idBeer}")
    public ResponseEntity<Integer> deleteBeerById(@PathVariable @NonNull Integer idBeer) {
        return deleteBeerService.deleteBeerById(idBeer);
    }
}
