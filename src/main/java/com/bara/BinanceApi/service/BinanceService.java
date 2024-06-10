package com.bara.BinanceApi.service;

import com.bara.BinanceApi.responseModel.ResponseModel;

public interface BinanceService {


     ResponseModel getCurrentPrice(String symbol);
}
