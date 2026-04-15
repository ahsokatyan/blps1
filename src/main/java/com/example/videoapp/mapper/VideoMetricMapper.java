package com.example.videoapp.mapper;

import com.example.videoapp.dto.VideoMetricResponse;
import com.example.videoapp.entity.VideoMetric;
import org.springframework.stereotype.Component;

@Component
public class VideoMetricMapper {

    public VideoMetricResponse toResponse(VideoMetric metric) {
        VideoMetricResponse response = new VideoMetricResponse();
        response.setId(metric.getId());
        response.setVideoId(metric.getVideo().getId());
        response.setPeriodStart(metric.getPeriodStart());
        response.setPeriodEnd(metric.getPeriodEnd());
        response.setViews(metric.getViews());
        response.setClicks(metric.getClicks());
        response.setEstimatedRevenue(metric.getEstimatedRevenue());
        response.setCalculated(metric.isCalculated());
        return response;
    }
}
