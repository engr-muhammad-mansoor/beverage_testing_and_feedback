package at.itsec.fhstp.beveragetasting.repository;

import at.itsec.fhstp.beveragetasting.model.Beverage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import at.itsec.fhstp.beveragetasting.model.Tasting;

import java.util.List;

@Repository
public interface TastingsRepository extends JpaRepository<Tasting, Integer>, TastingsRepositoryCustom {

    void deleteByBeveragesContains(Beverage beverage);
    List<Tasting> findByBeveragesContains(Beverage beverage);
    Tasting findByName(String verkostungDeutscherBiere);
}