package pt.demo.beer.features.beer.getbyid;

import lombok.RequiredArgsConstructor;
import pt.demo.beer.records.BeerResponseRecord;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GetBeerByIdController {

    private final GetBeerByIdService getBeerByIdService;

    @GetMapping("/beer/{idBeer}")
    public ResponseEntity<BeerResponseRecord> getBeer(@PathVariable Integer idBeer) {
        return getBeerByIdService.getBeerById(idBeer);
    }
}
