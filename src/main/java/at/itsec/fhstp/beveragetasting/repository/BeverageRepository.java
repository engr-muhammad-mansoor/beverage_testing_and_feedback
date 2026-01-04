package at.itsec.fhstp.beveragetasting.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import at.itsec.fhstp.beveragetasting.model.Beverage;

@Repository
public interface BeverageRepository extends JpaRepository<Beverage, Integer> {
    @Transactional
    Boolean deleteByName(String beverageName);

    Beverage findByName(String beverageName);
}