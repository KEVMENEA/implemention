package model;

import lombok.Data;
import java.util.Date;
import java.util.Set;

@Data
public class Account {
    private Integer id;
    private String accountName;
    private String accountNumber;
    private Date expireData;
    private Date createdDate;
    private Double cash = 0.0;

    private Set<Transaction> transactionset;
}
