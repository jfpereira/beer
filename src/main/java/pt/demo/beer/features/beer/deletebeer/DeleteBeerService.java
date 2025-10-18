package pt.demo.beer.features.beer.deletebeer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.repositories.BeerRepository;

import java.util.Optional;

/**
 * Service class responsible for handling the business logic of deleting a beer.
 * <p>
 * This service verifies whether a beer exists before deleting it from the database.
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class DeleteBeerService {

    private final BeerRepository beerRepository;

    /**
     * Deletes a beer from the database by its ID if it exists.
     *
     * @param idBeer the ID of the beer to delete
     * @return a {@link ResponseEntity} containing:
     * <ul>
     *   <li>{@code 200 OK} with the beer ID if successfully deleted</li>
     *   <li>{@code 404 Not Found} if the beer does not exist</li>
     * </ul>
     */
    public ResponseEntity<Integer> deleteBeerById(Integer idBeer) {

        log.info("Delete beer with id {}", idBeer);

        Optional<BeerEntity> beerToDelete = beerRepository.findById(idBeer);

        if(beerToDelete.isEmpty()) {
            log.info("BeerComponent with id {} not found", idBeer);
            return ResponseEntity.notFound().build();
        }

        beerRepository.deleteById(idBeer);

        log.info("BeerComponent with id {} deleted", idBeer);

        return ResponseEntity.ok(idBeer);
    }
}
