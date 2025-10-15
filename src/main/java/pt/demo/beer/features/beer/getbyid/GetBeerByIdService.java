package pt.demo.beer.features.beer.getbyid;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.repositories.BeerRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetBeerByIdService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    public ResponseEntity<BeerResponseRecord> getBeerById(Integer id) {

        Optional<BeerEntity> beerEntity = beerRepository.findById(id);

        if(beerEntity.isEmpty()) {
            log.info("Beer not found with id {}", id);
            return ResponseEntity.notFound().build();
        }

        log.info("Beer found with id {}", id);

        return ResponseEntity.ok(beerMapper.toBeerRecord(beerEntity.get()));
    }
}
