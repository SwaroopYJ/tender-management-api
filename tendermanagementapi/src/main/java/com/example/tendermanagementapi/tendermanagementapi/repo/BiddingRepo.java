package com.example.tendermanagementapi.tendermanagementapi.repo;

import com.example.tendermanagementapi.tendermanagementapi.model.BiddingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BiddingRepo extends JpaRepository<BiddingModel, Integer> {

    boolean existsByBiddingId(int  biddingId);

    List<BiddingModel> findByBidAmountGreaterThan(double bidAmount);
}
