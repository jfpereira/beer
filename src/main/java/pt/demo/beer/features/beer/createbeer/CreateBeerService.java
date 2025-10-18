package pt.demo.beer.features.beer.createbeer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerRequestRecord;
import pt.demo.beer.repositories.BeerRepository;

/**
 * Service class responsible for the business logic of creating a new beer entry.
 * <p>
 * This class validates the request, ensures no duplicate beer exists,
 * maps the request data to an entity, and persists it in the database.
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CreateBeerService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    /**
     * Creates a new beer if it does not already exist in the database.
     *
     * @param beerRequestRecord the incoming request containing beer details
     * @return a {@link ResponseEntity} containing:
     * <ul>
     *   <li>{@code 200 OK} with the beer ID if successfully created</li>
     *   <li>{@code 400 Bad Request} if a beer with the same name and type already exists</li>
     * </ul>
     */
    ResponseEntity<Integer> createBeer(BeerRequestRecord beerRequestRecord) {

        log.info("Creating new BeerComponent.");

        if(beerRepository.findByNameAndType(beerRequestRecord.name(), beerRequestRecord.type()).isPresent()) {
            log.info("BeerComponent already exists.");
            return ResponseEntity.badRequest().build();
        }

        BeerEntity beerEntity = beerMapper.toBeerEntity(beerRequestRecord);

        beerRepository.save(beerEntity);

        log.info("BeerComponent successfully created, with id {}", beerEntity.getIdBeer());

        return ResponseEntity.ok(beerEntity.getIdBeer());
    }
}
