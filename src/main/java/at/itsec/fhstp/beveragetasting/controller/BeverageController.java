package at.itsec.fhstp.beveragetasting.controller;

import at.itsec.fhstp.beveragetasting.DTOs.BeverageDTO;
import at.itsec.fhstp.beveragetasting.model.Beverage;
import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.model.Tasting;
import at.itsec.fhstp.beveragetasting.repository.BeverageRatingRepository;
import at.itsec.fhstp.beveragetasting.repository.BeverageRepository;
import at.itsec.fhstp.beveragetasting.repository.TastingsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/beverages")
public class BeverageController {

    @Autowired
    private BeverageRepository beverageRepository;
    @Autowired
    private BeverageRatingRepository beverageRatingRepository;
    @Autowired
    private TastingsRepository tastingRepository;

    @GetMapping("/")
    public String getBeverages(Model model) {
        List<BeverageDTO> allBeverages = getBeverageData();
        // Filter beverages based on type
        List<BeverageDTO> germanBeverages = allBeverages.stream()
                .filter(beverage -> "deutscher".equals(beverage.getBeverageType()))
                .collect(Collectors.toList());
        List<BeverageDTO> austrianBeverages = allBeverages.stream()
                .filter(beverage -> "österreichischer".equals(beverage.getBeverageType()))
                .collect(Collectors.toList());
        List<BeverageDTO> defaultBeverages = allBeverages.stream()
                .filter(beverage -> "defaultType".equals(beverage.getBeverageType()))
                .collect(Collectors.toList());
        model.addAttribute("germanBeverages", germanBeverages);
        model.addAttribute("austrianBeverages", austrianBeverages);
        model.addAttribute("defaultBeverages", allBeverages);
        model.addAttribute("newBeverage", new Beverage()); // for the form
        return "beverages";
    }

    private List<BeverageDTO> getBeverageData() {
        List<BeverageRating> ratings = beverageRatingRepository.findAll();
        List<Beverage> beverageList = beverageRepository.findAll();
        List<BeverageDTO> beverageDTOS = new ArrayList<>();

        for (Beverage beverage : beverageList) {
            BeverageDTO beverageDTO = null;

            for (BeverageRating bev : ratings) {
                if (bev.getBeverage().getName().equals(beverage.getName())) {
                    if (bev.getTasting().getName().equals("Verkostung österreichischer Biere")) {
                        beverageDTO = new BeverageDTO(beverage.getName(), "österreichischer");
                    } else if (bev.getTasting().getName().equals("Verkostung deutscher Biere")) {
                        beverageDTO = new BeverageDTO(beverage.getName(), "deutscher");
                    }

                    // If you only want to consider the first match, break out of the inner loop
                    break;
                }
            }

            // If no matching BeverageRating was found, create a default BeverageDTO
            if (beverageDTO == null) {
                beverageDTO = new BeverageDTO(beverage.getName(), "defaultType");
            }

            beverageDTOS.add(beverageDTO);
        }

        return beverageDTOS;
    }

    @PostMapping("/new")
    public String createBeverage(@RequestParam String beverageName,@RequestParam String type) {
        Beverage newBeverage = new Beverage();
        newBeverage.setName(beverageName);
        Beverage newlyAddedBeverage = beverageRepository.save(newBeverage);
        if (type.equals("österreichisch")){
            Tasting beerTasting = tastingRepository.findByName("Verkostung österreichischer Biere");
            List<Beverage> updatedBeverages = beerTasting.getBeverages();
            updatedBeverages.add(newlyAddedBeverage);
            beerTasting.setBeverages(updatedBeverages);
            tastingRepository.save(beerTasting);
        }
        if(type.equals("Deutsch")){
            Tasting beerTasting = tastingRepository.findByName("Verkostung deutscher Biere");
            List<Beverage> updatedBeverages = beerTasting.getBeverages();
            updatedBeverages.add(newlyAddedBeverage);
            beerTasting.setBeverages(updatedBeverages);
            tastingRepository.save(beerTasting);
        }
        return "beverageAdditionSuccess";
    }


    @PostMapping("/delete")
    @Transactional
    public String deleteBeverage(@RequestParam String beverageName) {
        Beverage beverage = beverageRepository.findByName(beverageName);

        // Check if the beverage exists
        if (beverage != null) {
            // Delete related BeverageRating entities
            List<Tasting> tastings = tastingRepository.findByBeveragesContains(beverage);

            // Remove the relationship between each tasting and the beverage
            tastings.forEach(tasting -> tasting.getBeverages().remove(beverage));
beverageRatingRepository.deleteByBeverage(beverage);
            // Save the tastings to update the relationships in the database
            tastingRepository.saveAll(tastings);

            // Finally, delete the beverage
            beverageRepository.delete(beverage);
        return "beverageDeletionSuccess";
    }return null;}


}
