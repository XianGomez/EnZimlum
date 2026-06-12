package edu.teamrocket.enzinium;

public class TokenContract {
    private Address address;
    private String name;
    private String symbol;
    private int totalSupply;
    private double tokenPrice;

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

    public String getSymbol() {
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

    public int getTotalSupply() {
        return totalSupply;
    }

    @Override
    public String toString() {
        return "Address: " + this.address.getPK().hashCode() + "\n"
               + "Name: " + this.getName()+ "\n"
               + "Symbol: " + this.getSymbol()+ "\n"
               + "Total supply: " + this.getTotalSupply()+ "\n"
               + "Token Price: " + this.getTokenPrice()+ "\n";
    }
}
