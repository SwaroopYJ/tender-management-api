package com.example.tendermanagementapi.tendermanagementapi.service.serviceImpl;


import com.example.tendermanagementapi.tendermanagementapi.model.BiddingModel;
import com.example.tendermanagementapi.tendermanagementapi.repo.BiddingRepo;
import com.example.tendermanagementapi.tendermanagementapi.service.BiddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BiddingServiceImpl implements BiddingService {
    @Autowired
    private BiddingRepo biddingRepo;


    @Override
    public ResponseEntity<Object> postBidding(BiddingModel biddingModel) {
        if(biddingRepo.existsByBiddingId(biddingModel.getBiddingId())){
            return ResponseEntity.badRequest().build();
        }
        BiddingModel saved = biddingRepo.save(biddingModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Override
    public ResponseEntity<Object> getBidding(double bidAmount) {
        List<BiddingModel> result = biddingRepo.findByBidAmountGreaterThan(bidAmount);
        if(result == null || result.isEmpty()){
            return ResponseEntity.badRequest().body("no data available");
        }
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity<Object> updateBidding(int id, BiddingModel biddingModel) {
        BiddingModel model = biddingRepo.findById(id).orElse(null);

        if(model==null){
            return ResponseEntity.notFound().build();
        }
        if(biddingModel.getStatus()!=null){
            model.setStatus(biddingModel.getStatus());

        }
        BiddingModel saved = biddingRepo.save(model);

        return ResponseEntity.ok(saved);
    }

    @Override
    public ResponseEntity<Object> deleteBidding(int id) {

        if(!biddingRepo.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        biddingRepo.deleteById(id);
        
        return ResponseEntity.noContent().build();
    }
}


