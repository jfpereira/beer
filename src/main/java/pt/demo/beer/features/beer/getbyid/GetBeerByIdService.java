package pt.demo.beer.features.beer.getbyid;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.repositories.BeerRepository;

import java.util.Optional;

/**
 * Service class responsible for retrieving a single beer by its ID.
 * <p>
 * This service queries the database for the beer, converts it into a {@link BeerResponseRecord},
 * and returns it to the client. If the beer is not found, it returns an HTTP {@code 404 Not Found}.
 */
@Slf4j
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetBeerByIdService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    /**
     * Retrieves a beer by its ID.
     *
     * @param id the ID of the beer to look up
     * @return a {@link ResponseEntity} containing:
     * <ul>
     *   <li>{@code 200 OK} with the {@link BeerResponseRecord} if found</li>
     *   <li>{@code 404 Not Found} if the beer does not exist</li>
     * </ul>
     */
    public ResponseEntity<BeerResponseRecord> getBeerById(Integer id) {

        Optional<BeerEntity> beerEntity = beerRepository.findById(id);

        if(beerEntity.isEmpty()) {
            log.info("BeerComponent not found with id {}", id);
            return ResponseEntity.notFound().build();
        }

        log.info("BeerComponent found with id {}", id);

        return ResponseEntity.ok(beerMapper.toBeerRecord(beerEntity.get()));
    }
}
