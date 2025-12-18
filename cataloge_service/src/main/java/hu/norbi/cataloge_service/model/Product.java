package hu.norbi.cataloge_service.model;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Audited
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@NamedEntityGraph(
        name = "Product.category"
        , attributeNodes = @NamedAttributeNode("category")
)
public class Product {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    private double price;
    @ManyToOne
    private Category category;

}
