package com.example.videoapp.repository;

import com.example.videoapp.entity.VideoMetric;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoMetricRepository extends JpaRepository<VideoMetric, Long> {

    List<VideoMetric> findByVideo_Id(Long videoId);

    List<VideoMetric> findByVideo_Author_IdAndCalculatedFalseAndPeriodStartGreaterThanEqualAndPeriodEndLessThanEqual(
            Long authorId, LocalDate periodStart, LocalDate periodEnd);
}
