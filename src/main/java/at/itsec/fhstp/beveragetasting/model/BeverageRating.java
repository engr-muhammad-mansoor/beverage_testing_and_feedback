package at.itsec.fhstp.beveragetasting.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "BEVERAGE_RATING")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BeverageRating {
    
    @Id
    @Column(name = "ID")
    @GeneratedValue
    private Integer id;
    
    @Column(name = "STARS")
    private Integer stars;

    @ManyToOne
    @JoinColumn(name = "RATING_ID")
    private Beverage beverage;

    @ManyToOne
    @JoinColumn(name = "TASTING_ID")
    private Tasting tasting;

    public BeverageRating(Tasting tasting, Beverage beverage, Integer stars) {
        this.stars = stars;
        this.beverage = beverage;
        this.tasting = tasting;
    }

}
