package com.bara.BinanceApi.controller;

import com.bara.BinanceApi.responseModel.ResponseModel;
import com.bara.BinanceApi.service.BinanceService;
import com.bara.BinanceApi.service.BinanceServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Binance API", description = "Endpoints for interacting with the Binance API")
@RequestMapping("/price")
public class BinanceController {

    private final BinanceServiceImpl binanceServiceImpl;

    public BinanceController(BinanceServiceImpl binanceServiceImpl) {
        this.binanceServiceImpl = binanceServiceImpl;
    }

    @Operation(summary = "Get a current price of cryptocurrency ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the price",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = ResponseModel.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid symbol supplied",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Price not found",
                    content = @Content)})
    @GetMapping("/pairs")
    public ResponseModel getPrice(@Parameter(description = "cryptocurrency symbol for which we are looking for a price") @RequestParam String symbol) {
        return binanceServiceImpl.getCurrentPrice(symbol);
    }
}
