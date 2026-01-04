package at.itsec.fhstp.beveragetasting.DTOs;

import lombok.Data;

@Data
public class BeverageDTO {
    private String beverageName;
    private String beverageType;
    private int rating;

    public BeverageDTO( String beverageName, String beverageType, int rating) {
        this.beverageName = beverageName;
        this.beverageType=beverageType;
        this.rating = rating;
    }

    public BeverageDTO(String beverageName, String beverageType) {
        this.beverageName = beverageName;
        this.beverageType = beverageType;
    }
}
