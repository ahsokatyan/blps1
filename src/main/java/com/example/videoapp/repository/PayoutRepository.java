package com.example.videoapp.repository;

import com.example.videoapp.entity.Payout;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayoutRepository extends JpaRepository<Payout, Long> {

    List<Payout> findByAuthor_IdOrderByCreatedAtDesc(Long authorId);
}
