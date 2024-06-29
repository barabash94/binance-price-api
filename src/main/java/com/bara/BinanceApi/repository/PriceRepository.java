package com.bara.BinanceApi.repository;
import com.bara.BinanceApi.model.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface PriceRepository extends  JpaRepository<PriceEntity,Long>{

    PriceEntity findTopByOrderByCreatedAtDesc();
    PriceEntity findTopBySymbolOrderByCreatedAtDesc(String symbol);
}
