package model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Data
public class Customer extends  User{
    private Set<Account> accounts = new HashSet<>();
}
