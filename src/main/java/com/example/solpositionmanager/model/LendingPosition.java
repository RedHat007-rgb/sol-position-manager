package com.example.solpositionmanager.model;

import java.math.BigDecimal;
import java.time.Instant;

public  class LendingPosition extends Position{

    private double apy;

    public LendingPosition( String walletAddress, String protocol, String assetSymbol, BigDecimal principalAmount, Instant depositTime, double apy) {
        super(walletAddress, protocol, assetSymbol, principalAmount, depositTime);



        if(principalAmount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("amount must be greater than zero");
        }
        if(apy<0){
            throw new IllegalArgumentException("APY cannot be negotiable");
        }
        this.apy = apy;
    }

    public Double getApy(){
        return this.apy;
    }

    @Override
    public BigDecimal calculateEarnings() {
        double days=getDaysHEld();
        if(days<=0){
            return  BigDecimal.ZERO;
        }

        BigDecimal raterpay=BigDecimal.valueOf(apy).divide(BigDecimal.valueOf(100),8,BigDecimal.ROUND_HALF_UP).divide(BigDecimal.valueOf(365),8,BigDecimal.ROUND_HALF_UP);
        BigDecimal earnings=getPrincipalAmount().multiply(raterpay).multiply(BigDecimal.valueOf(days));
        return earnings.setScale(6,BigDecimal.ROUND_HALF_UP);
    }
}
