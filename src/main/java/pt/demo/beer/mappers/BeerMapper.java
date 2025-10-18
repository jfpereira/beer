package pt.demo.beer.mappers;

import pt.demo.beer.records.BeerRequestRecord;
import pt.demo.beer.records.BeerResponseRecord;
import pt.demo.beer.entities.BeerEntity;

import org.springframework.stereotype.Component;

/**
 * Mapper component responsible for converting between {@link BeerEntity},
 * {@link BeerRequestRecord}, and {@link BeerResponseRecord} objects.
 * <p>
 * This class provides utility methods for mapping data between the persistence
 * layer (entity) and the API layer (records).
 */
@Component
public class BeerMapper {

    /**
     * Converts a {@link BeerEntity} into a {@link BeerResponseRecord}.
     * <p>
     * This method is typically used when returning beer data to the client.
     *
     * @param beerEntity the {@link BeerEntity} to convert
     * @return a {@link BeerResponseRecord} containing the mapped data
     */
    public BeerResponseRecord toBeerRecord(BeerEntity beerEntity) {
        return new BeerResponseRecord(beerEntity.getIdBeer(), beerEntity.getName(), beerEntity.getType());
    }

    /**
     * Converts a {@link BeerRequestRecord} into a {@link BeerEntity}.
     * <p>
     * This method is typically used when creating or updating a beer record
     * received from the client.
     *
     * @param beerRequestRecord the {@link BeerRequestRecord} containing request data
     * @return a new {@link BeerEntity} instance populated with the request data
     */
    public BeerEntity toBeerEntity(BeerRequestRecord beerRequestRecord) {

        BeerEntity  beerEntity = new BeerEntity();
        beerEntity.setName(beerRequestRecord.name());
        beerEntity.setType(beerRequestRecord.type());

        return beerEntity;
    }
}
