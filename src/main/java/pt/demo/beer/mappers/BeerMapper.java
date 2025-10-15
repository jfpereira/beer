package pt.demo.beer.mappers;

import pt.demo.beer.records.BeerRequestRecord;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.entities.BeerEntity;

import org.springframework.stereotype.Component;

@Component
public class BeerMapper {

    public BeerResponseRecord toBeerRecord(BeerEntity beerEntity) {
        return new BeerResponseRecord(beerEntity.getIdBeer(), beerEntity.getName(), beerEntity.getType());
    }

    public BeerEntity toBeerEntity(BeerRequestRecord beerRequestRecord) {

        BeerEntity  beerEntity = new BeerEntity();
        beerEntity.setName(beerRequestRecord.name());
        beerEntity.setType(beerRequestRecord.type());

        return beerEntity;
    }
}
