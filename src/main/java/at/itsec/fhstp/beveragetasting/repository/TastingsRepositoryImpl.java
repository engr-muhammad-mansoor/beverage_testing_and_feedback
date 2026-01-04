package at.itsec.fhstp.beveragetasting.repository;

import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.model.Tasting;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TastingsRepositoryImpl implements TastingsRepositoryCustom {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<BeverageRating> findRatingsByTasting(Tasting tasting) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<BeverageRating> cq = cb.createQuery(BeverageRating.class);
        Root<BeverageRating> beverageRatingPredicate = cq.from(BeverageRating.class);
        Predicate equalPredicateTasting = cb.equal(beverageRatingPredicate.get("tasting"), tasting);
        cq = cq.where(equalPredicateTasting);
        return entityManager.createQuery(cq).getResultList();
    }

}
