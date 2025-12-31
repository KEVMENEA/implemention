package model;

import java.util.HashSet;
import java.util.Set;

public class Admin extends User{
    private Set<Account> managedAccounts = new HashSet<>();
}
