package pt.demo.beer.features.beer.getall;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;

import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.repositories.BeerRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetAllBeerService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    public ResponseEntity<List<BeerResponseRecord>> getAllBeers() {

        log.info("Getting all beers.");

        List<BeerEntity> beerEntities = beerRepository.findAll();

        List<BeerResponseRecord> response = beerEntities.stream()
                .map(beerMapper::toBeerRecord)
                .toList();

        log.info("Get all beers success, with {} records.",  response.size());

        return ResponseEntity.ok(response);
    }
}
