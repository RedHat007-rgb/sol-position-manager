package com.example.solpositionmanager.controller;

import com.example.solpositionmanager.DTO.LendingPositionDto;
import com.example.solpositionmanager.model.LendingPosition;
import com.example.solpositionmanager.service.LendingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class PositionController{
    @Autowired
    private LendingService lendingService;

    @GetMapping("/lending/simulate")
    public ResponseEntity<LendingPositionDto> simulateLending(@RequestParam String wallet,@RequestParam String asset,@RequestParam String amount){
        BigDecimal depositAmount =new BigDecimal(amount);

        LendingPosition position =lendingService.createLendingPosition(wallet,"kamino lend",asset.toUpperCase(),depositAmount);
        LendingPositionDto dto=lendingService.toDto(position);
        return ResponseEntity.ok(dto);
    }

}
