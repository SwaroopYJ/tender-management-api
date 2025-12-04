package com.example.tendermanagementapi.tendermanagementapi.service;

import com.example.tendermanagementapi.tendermanagementapi.model.BiddingModel;
import org.springframework.http.ResponseEntity;

public interface BiddingService {

    ResponseEntity<Object> postBidding(BiddingModel biddingModel);

    ResponseEntity<Object> getBidding(double bidAmount);

    ResponseEntity<Object> updateBidding(int id, BiddingModel biddingModel);

    ResponseEntity<Object> deleteBidding(int id);


}
