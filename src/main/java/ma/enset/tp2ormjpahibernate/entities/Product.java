package ma.enset.tp2ormjpahibernate.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="PRODUCTS")
@Data @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Product {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private double price;
    private int quantity;
}