package at.itsec.fhstp.beveragetasting.repository;


import at.itsec.fhstp.beveragetasting.model.Beverage;
import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.model.Tasting;

import java.util.List;

public interface TastingsRepositoryCustom {

    public List<BeverageRating> findRatingsByTasting(Tasting tasting);


}