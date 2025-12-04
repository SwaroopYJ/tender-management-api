package com.example.tendermanagementapi.tendermanagementapi.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BiddingModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private Integer biddingId;

    private final String projectName = "Metro Phase V 2024";

    private Double bidAmount;

    private Double yearToComplete;

    private String dateOfBidding;

    private String status = "pending";

    private int bidderId;
}
