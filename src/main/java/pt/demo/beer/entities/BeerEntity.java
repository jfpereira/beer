package pt.demo.beer.entities;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "T_BEER")
public class BeerEntity {

    @Id
    @Column(name = "id_beer", columnDefinition = "int(10) unsigned")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idBeer;

    @Column(name = "name", columnDefinition = "varchar(100)")
    private String name;

    @Column(name = "type", columnDefinition = "varchar(50)")
    private String type;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
