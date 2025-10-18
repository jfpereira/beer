package pt.demo.beer.features.beer.getall;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;

import org.springframework.transaction.annotation.Transactional;
import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.repositories.BeerRepository;

import java.util.List;

/**
 * Service class responsible for retrieving all beers from the database.
 * <p>
 * This class handles the business logic for fetching all beer records and mapping them
 * into {@link BeerResponseRecord} objects to be returned to the client.
 */
@Slf4j
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetAllBeerService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    /**
     * Retrieves all beer records from the database and maps them to response objects.
     *
     * @return a {@link ResponseEntity} containing:
     * <ul>
     *   <li>{@code 200 OK} with the list of {@link BeerResponseRecord} objects if successful</li>
     *   <li>An empty list if there are no beers in the database</li>
     * </ul>
     */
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
