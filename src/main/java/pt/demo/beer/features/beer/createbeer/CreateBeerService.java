package pt.demo.beer.features.beer.createbeer;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pt.demo.beer.entities.BeerEntity;
import pt.demo.beer.mappers.BeerMapper;
import pt.demo.beer.records.BeerRequestRecord;
import pt.demo.beer.repositories.BeerRepository;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CreateBeerService {

    private final BeerMapper beerMapper;
    private final BeerRepository beerRepository;

    ResponseEntity<Integer> createBeer(BeerRequestRecord beerRequestRecord) {

        log.info("Creating new Beer.");

        if(beerRepository.findByNameAndType(beerRequestRecord.name(), beerRequestRecord.type()).isPresent()) {
            log.info("Beer already exists.");
            return ResponseEntity.badRequest().build();
        }

        BeerEntity beerEntity = beerMapper.toBeerEntity(beerRequestRecord);

        beerRepository.save(beerEntity);

        log.info("Beer successfully created, with id {}", beerEntity.getIdBeer());

        return ResponseEntity.ok(beerEntity.getIdBeer());
    }
}
