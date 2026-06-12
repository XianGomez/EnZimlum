package edu.teamrocket.enzinium;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;

public class Address {

    private PublicKey PK;
    private PrivateKey SK;
    private double balance;
    private String symbol = "EZI";

    Address() {}

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPK(PublicKey PK) {
        this.PK = PK;
    }

    public PrivateKey getSK() {
        return SK;
    }

    public void setSK(PrivateKey SK) {
        this.SK = SK;
    }

    public PublicKey getPK() {
        return PK;
    }

    public void generateKeyPair() {
        KeyPair keyPair = GenSig.generateKeyPair();
        this.setSK(keyPair.getPrivate());
        this.setPK(keyPair.getPublic());
    }

    @Override
    public String toString() {
        return "PublicKey: " + this.getPK().hashCode()
        + ", Balance: " + this.getBalance()
        + this.symbol;
    }

    public void transferEZI(double enziniums) {
        this.setBalance(this.getBalance() + enziniums);
    }

    public void send(TokenContract contract, double enziniums) {
        if (this.getBalance() >= enziniums) {
            this.setBalance(this.getBalance() - enziniums);
            contract.payable(this, enziniums);
        }
    }

    

}
