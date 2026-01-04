package at.itsec.fhstp.beveragetasting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import at.itsec.fhstp.beveragetasting.model.Beverage;
import at.itsec.fhstp.beveragetasting.model.BeverageRating;
import at.itsec.fhstp.beveragetasting.model.Tasting;
import at.itsec.fhstp.beveragetasting.repository.BeverageRatingRepository;
import at.itsec.fhstp.beveragetasting.repository.BeverageRepository;
import at.itsec.fhstp.beveragetasting.repository.TastingsRepository;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class DatabaseSetup implements CommandLineRunner {

    private BeverageRepository beverageRepository;
    private BeverageRatingRepository ratingsRepository;
    private TastingsRepository tastingsRepository;
    
	public void run(String ... args) throws Exception {
        // clear the database
		ratingsRepository.deleteAll();
        tastingsRepository.deleteAll();
        beverageRepository.deleteAll();

        createAustrianBeerTasting();
        createGermanBeerTasting();
	}

    private void createAustrianBeerTasting() {
        List<Beverage> beers = new ArrayList<>();        
        // insert the beers to the database
        Beverage freistaedter = new Beverage();
        freistaedter.setName("Freistädter");
        beverageRepository.save(freistaedter);
        beers.add(freistaedter);
        
        Beverage zipferKeller = new Beverage();
        zipferKeller.setName("Zipfer Keller Bier");
        beverageRepository.save(zipferKeller);
        beers.add(zipferKeller);

        Beverage zipferMaerzen = new Beverage();
        zipferMaerzen.setName("Zipfer Märzen");
        beverageRepository.save(zipferMaerzen);
        beers.add(zipferMaerzen);

        Beverage goesser = new Beverage();
        goesser.setName("Gösser");
        beverageRepository.save(goesser);
        beers.add(goesser);

        Beverage schwechater = new Beverage();
        schwechater.setName("Schwechater");
        beverageRepository.save(schwechater);
        beers.add(schwechater);

        Beverage puntigamer = new Beverage();
        puntigamer.setName("Puntigamer");
        beverageRepository.save(puntigamer);
        beers.add(puntigamer);

        Beverage stiegl = new Beverage();
        stiegl.setName("Stiegl");
        beverageRepository.save(stiegl);
        beers.add(stiegl);

        // create one beer tasting
        Tasting beerTasting = new Tasting();    
        beerTasting.setName("Verkostung österreichischer Biere");
        beerTasting.setBeverages(beers);
        beerTasting.setDescription("In dieser Verkostung widmen wir uns den bekannten typischen österreichischen Biersorten. Aufgrund der Vielzahl guter Biere bieten wir nur eine kleine Auswahl.");
        tastingsRepository.save(beerTasting);
    }

    private void createGermanBeerTasting() {
        List<Beverage> beers = new ArrayList<>();        
        // insert the beers to the database
        Beverage krombacher = new Beverage();
        krombacher.setName("Krombacher");
        beverageRepository.save(krombacher);
        beers.add(krombacher);
        
        Beverage becks = new Beverage();
        becks.setName("Beck's");
        beverageRepository.save(becks);
        beers.add(becks);

        Beverage warsteiner = new Beverage();
        warsteiner.setName("Warsteiner");
        beverageRepository.save(warsteiner);
        beers.add(warsteiner);

        Beverage erdinger = new Beverage();
        erdinger.setName("Erdinger");
        beverageRepository.save(erdinger);
        beers.add(erdinger);

        Beverage bitburger = new Beverage();
        bitburger.setName("Bitburger");
        beverageRepository.save(bitburger);
        beers.add(bitburger);

        Beverage paulaner = new Beverage();
        paulaner.setName("Paulaner");
        beverageRepository.save(paulaner);
        beers.add(paulaner);

        Beverage radeberger = new Beverage();
        radeberger.setName("Radeberger");
        beverageRepository.save(radeberger);
        beers.add(radeberger);

        // create one beer tasting
        Tasting beerTasting = new Tasting();    
        beerTasting.setName("Verkostung deutscher Biere");
        beerTasting.setBeverages(beers);
        beerTasting.setDescription("Auch Deutschland gilt als großartige Biernation. In dieser Verkostung suchen wir den geschmacklichen Sieger unseres Nachbarlands.");

        tastingsRepository.save(beerTasting);
    }

}
