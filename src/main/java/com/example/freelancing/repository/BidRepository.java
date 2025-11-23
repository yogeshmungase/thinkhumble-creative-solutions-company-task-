package com.example.freelancing.repository;

import com.example.freelancing.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BidRepository extends JpaRepository<Bid, String> {

    List<Bid> findByProject_ProjectId(String projectId);
}
