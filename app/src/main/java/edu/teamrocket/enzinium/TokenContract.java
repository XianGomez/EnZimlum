package edu.teamrocket.enzinium;

import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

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

    @Override
    public String toString() {
        return "Address: " + this.address.getPK().hashCode() + "\n"
               + "Name: " + this.getName()+ "\n"
               + "Symbol: " + this.symbol()+ "\n"
               + "Total supply: " + this.totalSupply()+ "\n"
               + "Token Price: " + this.getTokenPrice()+ "\n";
    }

    

    
}
