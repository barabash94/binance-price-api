package com.bara.BinanceApi.responseModel;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;


@Data
public class ResponseModel {

    private String symbol;
    private String price;

}
