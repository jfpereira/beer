package pt.demo.beer.repositories;

import pt.demo.beer.entities.BeerEntity;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository
public interface BeerRepository extends JpaRepository<BeerEntity, Integer> {

    Optional<BeerEntity> findByNameAndType(String name, String type);
}
