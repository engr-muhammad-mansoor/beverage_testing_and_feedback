package at.itsec.fhstp.beveragetasting.controller;

import at.itsec.fhstp.beveragetasting.DTOs.BeverageDTO;
import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.model.Tasting;
import at.itsec.fhstp.beveragetasting.repository.BeverageRatingRepository;
import at.itsec.fhstp.beveragetasting.repository.TastingsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@AllArgsConstructor
public class RootController {

    private TastingsRepository tastingsRepository;
    private BeverageRatingRepository beverageRatingRepository;

    @GetMapping(path = "/")
    public String indexPage(Model model) {
        List<Tasting> tastings = tastingsRepository.findAll();
        for (Tasting tasting : tastings) {
            fillTastingMetadata(tasting);
        }
        List<BeverageDTO> beverages = getBeverageData();
        model.addAttribute("tastings", tastings);
        model.addAttribute("beverages", beverages);
        return "index";
    }

    private List<BeverageDTO> getBeverageData() {
        List<BeverageRating> ratings = beverageRatingRepository.findAll();
        List<BeverageDTO> beverageDTOS = new ArrayList<>();
        BeverageDTO beverageDTO = null;
        for (BeverageRating bev : ratings) {
            if(bev.getTasting().getName().equals("Verkostung österreichischer Biere")) {
                beverageDTO = new BeverageDTO(bev.getBeverage().getName(), "österreichischer", bev.getStars());
            }
            if(bev.getTasting().getName().equals("Verkostung deutscher Biere")) {
                beverageDTO = new BeverageDTO(bev.getBeverage().getName(), "deutscher", bev.getStars());
            }
            beverageDTOS.add(beverageDTO);
        }
        return beverageDTOS;
    }

    private void fillTastingMetadata(Tasting tasting) {
        int beverageCount = tasting.getBeverages().size();
        List<BeverageRating> ratings = tastingsRepository.findRatingsByTasting(tasting);
        int ratingsCounts = ratings.size();
        tasting.setNumberOfRatings(ratingsCounts / beverageCount);

        int sum = ratings.stream().mapToInt(BeverageRating::getStars).sum();
        if (ratingsCounts == 0) {
            tasting.setAvgRatingStars(0);
        } else {
            int averageRounded = sum / ratingsCounts;
            tasting.setAvgRatingStars(averageRounded);
        }
    }
}
