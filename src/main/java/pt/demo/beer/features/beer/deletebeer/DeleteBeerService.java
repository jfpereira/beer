package pt.demo.beer.features.beer.deletebeer;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.repositories.BeerRepository;

import java.util.Optional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class DeleteBeerService {

    private final BeerRepository beerRepository;

    public ResponseEntity<Integer> deleteBeerById(Integer idBeer) {

        log.info("Delete beer with id {}", idBeer);

        Optional<BeerEntity> beerToDelete = beerRepository.findById(idBeer);

        if(beerToDelete.isEmpty()) {
            log.info("Beer with id {} not found", idBeer);
            return ResponseEntity.notFound().build();
        }

        beerRepository.deleteById(idBeer);

        log.info("Beer with id {} deleted", idBeer);

        return ResponseEntity.ok(idBeer);
    }
}
