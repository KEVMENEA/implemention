package model;

import lombok.Data;

import java.util.Date;
@Data
public class Transaction {
    private Integer Id;
    private String hash;
    private Date CreatedDate;
    private Account sender;
}
