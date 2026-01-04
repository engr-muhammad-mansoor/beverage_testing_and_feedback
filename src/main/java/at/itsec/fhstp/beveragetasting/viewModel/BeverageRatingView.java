package at.itsec.fhstp.beveragetasting.viewModel;

import at.itsec.fhstp.beveragetasting.model.BeverageRating;

import java.util.ArrayList;
import java.util.List;


import at.itsec.fhstp.beveragetasting.model.Tasting;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Getter
@Setter
public class BeverageRatingView implements Validator {

    private Tasting tasting;
    private String title;
    private int beverageCount;
    private List<BeverageRating> beverageRatings;
    private String error;

    private final static String MSG = "Unvollständige Bewertung. Alle Getränke müssen bewertet werden.";

    public BeverageRatingView(Tasting tasting, List<BeverageRating> beverageRatings, int beverageCount) {
        this.tasting = tasting;
        this.beverageRatings = beverageRatings;
        this.beverageCount = beverageCount;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return BeverageRatingView.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        BeverageRatingView view = (BeverageRatingView) target;
        if (view != null) {
            List<BeverageRating> ratings = view.getBeverageRatings();
            if (ratings != null) {
                long submittedRatings = ratings.stream().filter(r -> r.getStars() != null).count();
                if (submittedRatings < beverageCount) {
                    errors.reject(MSG);
                }
            }else {
                errors.reject(MSG);
            }
        }else {
            errors.reject(MSG);
        }
    }

}
