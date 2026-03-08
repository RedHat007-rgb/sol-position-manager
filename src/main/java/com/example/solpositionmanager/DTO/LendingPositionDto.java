package com.example.solpositionmanager.DTO;

import lombok.Getter;

import java.math.BigDecimal;
@Getter
public class LendingPositionDto {
    private String assetSymbol;
    private BigDecimal depositedamount;
    private double apy;
    private BigDecimal earnedInterset;
    private BigDecimal totalValue;

    public LendingPositionDto(String assetSymbol, BigDecimal depositedAmount, double apy, BigDecimal earnedInterset, BigDecimal totalValue) {
        this.assetSymbol = assetSymbol;
        this.depositedamount = depositedAmount;
        this.apy = apy;
        this.earnedInterset = earnedInterset;
        this.totalValue = totalValue;
    }





}
