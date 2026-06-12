package edu.teamrocket.enzinium;

import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class TokenContract {
    private final Address address;
    private String name;
    private String symbol;
    private double totalSupply;
    private double tokenPrice;
    private Map<PublicKey, Double> balances = new HashMap<>();

    TokenContract(Address address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String symbol() {
        return symbol;
    }

    public void setTokenPrice(double tokenPrice) {
        this.tokenPrice = tokenPrice;
    }

    public double getTokenPrice() {
        return tokenPrice;
    }

    public void setTotalSupply(int totalSupply) {
        this.totalSupply = totalSupply;
    }

    public double totalSupply() {
        return totalSupply;
    }
    
    public Map<PublicKey, Double> getBalances() {
        return balances;
    }

    public void addOwner(PublicKey PK, Double totalSupply) {
        this.getBalances().putIfAbsent(PK, totalSupply);
    }

    public int numOwners() {
        return this.getBalances().size();
    }

    public Double balanceOf(PublicKey pk) {
        return this.getBalances().getOrDefault(pk, 0.0);
    }

    

    public void require(boolean condition) {
        if (!condition) {
            throw new IllegalArgumentException("No hay suficientes fondos");
        }
    }

    public void transfer(PublicKey pk, double units) {
        try {
            PublicKey ownerPK = this.address.getPK();
            
            require(balanceOf(ownerPK) >= units);
            
            this.getBalances().put(ownerPK, balanceOf(ownerPK) - units);
            this.getBalances().put(pk, balanceOf(pk) + units);
            
        } catch (IllegalArgumentException e) {}
    }

    public void transfer(PublicKey senderPK, PublicKey destinationKey, double units) {
        try {
            require(balanceOf(senderPK) >= units);
            this.getBalances().put(senderPK, balanceOf(senderPK) - units);
            this.getBalances().put(destinationKey, balanceOf(destinationKey) + units);

        } catch (IllegalArgumentException e) {}
    } 

    public String owners() {
    PublicKey ownerPK = this.address.getPK();

        return this.getBalances().entrySet().stream()
            .filter(entry -> !entry.getKey().equals(ownerPK))
            .map(entry -> "Owner: " + entry.getKey().hashCode() + " Tokens: " + entry.getValue())
            .collect(Collectors.joining("\n"));
    }

    public double totalTokensSold() {

        return this.getBalances().entrySet().stream()
            .filter(entry -> !entry.getKey().equals(this.address.getPK()))
            .mapToDouble(entry -> entry.getValue())
            .sum();
    }

    public void payable(Address recipient, double enziniums) {
        double ticketsToBuy = enziniums / this.getTokenPrice();
        
        this.transfer(recipient.getPK(), ticketsToBuy);
        this.address.transferEZI(enziniums);
    }

    @Override
    public String toString() {
        return "Address: " + this.address.getPK().hashCode() + "\n"
               + "Name: " + this.getName()+ "\n"
               + "Symbol: " + this.symbol()+ "\n"
               + "Total supply: " + this.totalSupply()+ "\n"
               + "Token Price: " + this.getTokenPrice()+ "\n";
    }

    
    
}
