package model;

import lombok.Data;
import java.util.Date;

@Data
public class Card {
    private Integer id;
    private String cardName;
    private String cardNumber;
    private String cvv;
    private Date expiredDate;
    private Account holder;

}
