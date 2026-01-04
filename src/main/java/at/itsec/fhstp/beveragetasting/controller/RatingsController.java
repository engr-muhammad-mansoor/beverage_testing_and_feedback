package at.itsec.fhstp.beveragetasting.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import at.itsec.fhstp.beveragetasting.model.Beverage;
import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.repository.BeverageRatingRepository;
import at.itsec.fhstp.beveragetasting.viewModel.BeverageRatingView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import at.itsec.fhstp.beveragetasting.model.Tasting;
import at.itsec.fhstp.beveragetasting.repository.TastingsRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.support.RequestContextUtils;

@Controller
@AllArgsConstructor
public class RatingsController {
    private TastingsRepository tastingsRepository;

    private BeverageRatingRepository ratingsRepository;

    @GetMapping(path = "/rating/new/{id}")
    public String newRatingPage(@Valid @ModelAttribute("ratingView") BeverageRatingView view, BindingResult bindingResult, Model model, @PathVariable Integer id, HttpServletRequest request) {
        Map<String, ?> flashMap = RequestContextUtils.getInputFlashMap(request);

        Optional<Tasting> maybeTasting = tastingsRepository.findById(id);
        if (maybeTasting.isPresent()) {
            Tasting tasting = maybeTasting.get();

            List<Beverage> beverages = tasting.getBeverages();
            List<BeverageRating> beverageRatings = new ArrayList<>();
            for (Beverage beverage : beverages) {
                BeverageRating rating = new BeverageRating();
                rating.setTasting(tasting);
                rating.setBeverage(beverage);
                beverageRatings.add(rating);
            }

            // restore already submitted ratings
            if (flashMap != null) {
                if (flashMap.containsKey("ratings")) {
                    List<BeverageRating> submittedRatings = (List<BeverageRating>) flashMap.get("ratings");
                    if (submittedRatings != null) {
                        int counter = 0;
                        for (BeverageRating submitted : submittedRatings) {
                            Integer submittedStars = submitted.getStars();
                            beverageRatings.get(counter).setStars(submittedStars);
                            counter++;
                        }
                    }
                }
            }

            BeverageRatingView ratingView = new BeverageRatingView(tasting, beverageRatings, beverages.size());
            if (flashMap != null && flashMap.containsKey("error")) {
                ratingView.setError(flashMap.get("error").toString());
            }
            model.addAttribute("ratingView", ratingView);

            return "beverageRating";
        }

        return "error/invalid_tasting";
    }

    @PostMapping(path = "/rating/save")
    public String saveRatingPage(@Valid @ModelAttribute("ratingView") BeverageRatingView ratingView, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        ratingView.validate(ratingView, bindingResult);
        if (bindingResult.hasErrors()) {
            Integer tastingid = ratingView.getTasting().getId();
            redirectAttributes.addFlashAttribute("ratings", ratingView.getBeverageRatings());
            redirectAttributes.addFlashAttribute("error", bindingResult.getAllErrors().get(0).getCode());
            return "redirect:/rating/new/" + tastingid;
        }

        int tastingId = ratingView.getTasting().getId();
        Tasting tasting = tastingsRepository.findById(tastingId).get();
        int counter = 0;
        for (Beverage beverage : tasting.getBeverages()) {
            Integer stars = ratingView.getBeverageRatings().get(counter).getStars();
            BeverageRating rating = new BeverageRating(tasting, beverage, stars);
            ratingsRepository.save(rating);
            counter++;
        }
        return "successRating";
    }

}
