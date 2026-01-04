package at.itsec.fhstp.beveragetasting.repository;

import at.itsec.fhstp.beveragetasting.model.Beverage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import at.itsec.fhstp.beveragetasting.model.BeverageRating;

@Repository
public interface BeverageRatingRepository extends JpaRepository<BeverageRating, Integer> {

    void deleteByBeverage(Beverage beverage);

}