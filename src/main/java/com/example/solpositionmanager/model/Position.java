package com.example.solpositionmanager.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public abstract class Position {
    private String id;
    private String walletAddress;
    private String protocol;
    private String AssetSymbol;
    private BigDecimal principalAmount;
    private Instant depositTime;


    public Position(String walletAddress, String protocol, String assetSymbol, BigDecimal principalAmount, Instant depositTime) {

        this.walletAddress = walletAddress;
        this.protocol = protocol;
        AssetSymbol = assetSymbol;
        this.principalAmount = principalAmount;
        this.depositTime = depositTime;
    }


    public abstract BigDecimal calculateEarnings();

    public double getDaysHEld(){
        if(depositTime==null){
            return 0.0;
        }
        long seconds=Instant.now().getEpochSecond()-depositTime.getEpochSecond();
        return seconds/(24.0 * 3600.0);
    }


    public BigDecimal getTotalValue(){
        return  principalAmount.add(calculateEarnings());
    }
}
