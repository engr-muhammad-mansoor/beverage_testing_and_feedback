package at.itsec.fhstp.beveragetasting.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TASTING")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tasting {

    @Id
    @Column(name = "ID")
    @GeneratedValue
    private Integer id;
    @Column(name = "NAME")
    private String name;
    @Column(name = "DESCRIPTION")
    private String description;
    public int getBeverageCount() {
        return beverages.size();
    }

    @ManyToMany
    @JoinTable(name="JT_TASTING_BEVERAGE", 
        joinColumns=
            @JoinColumn(name = "TASTING_ID", referencedColumnName = "ID"),
        inverseJoinColumns=
            @JoinColumn(name = "BEVERAGE_ID", referencedColumnName = "ID"))
    private List<Beverage> beverages;

    @Transient
    private int numberOfRatings;

    @Transient
    private int avgRatingStars;

}
