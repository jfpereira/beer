package pt.demo.beer.features.beer.getall;

import lombok.RequiredArgsConstructor;
import pt.demo.beer.records.BeerResponseRecord;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class GetAllBeersController {

    private final GetAllBeerService getAllBeerService;

    @GetMapping("/beer")
    public ResponseEntity<List<BeerResponseRecord>> getAllBeers() {
        return getAllBeerService.getAllBeers();
    }
}
