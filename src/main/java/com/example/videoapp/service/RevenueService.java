package com.example.videoapp.service;

import com.example.videoapp.dto.CreateVideoMetricRequest;
import com.example.videoapp.entity.MonetizationStatus;
import com.example.videoapp.entity.Video;
import com.example.videoapp.entity.VideoMetric;
import com.example.videoapp.entity.VideoStatus;
import com.example.videoapp.exception.BadRequestException;
import com.example.videoapp.repository.VideoMetricRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RevenueService {

    private final VideoMetricRepository videoMetricRepository;
    private final VideoService videoService;

    public RevenueService(VideoMetricRepository videoMetricRepository, VideoService videoService) {
        this.videoMetricRepository = videoMetricRepository;
        this.videoService = videoService;
    }

    @Transactional
    public VideoMetric addMetric(Long videoId, CreateVideoMetricRequest request) {
        if (request.getPeriodEnd().isBefore(request.getPeriodStart())) {
            throw new BadRequestException("periodEnd must be greater than or equal to periodStart");
        }

        Video video = videoService.getById(videoId);
        if (video.getStatus() != VideoStatus.PUBLISHED || video.getMonetizationStatus() != MonetizationStatus.ALLOWED) {
            throw new BadRequestException("Metrics can be added only for monetized published videos");
        }

        VideoMetric metric = new VideoMetric();
        metric.setVideo(video);
        metric.setPeriodStart(request.getPeriodStart());
        metric.setPeriodEnd(request.getPeriodEnd());
        metric.setViews(request.getViews());
        metric.setClicks(request.getClicks());
        metric.setEstimatedRevenue(request.getEstimatedRevenue());
        metric.setCalculated(false);
        return videoMetricRepository.save(metric);
    }

    @Transactional(readOnly = true)
    public List<VideoMetric> getMetrics(Long videoId) {
        videoService.getById(videoId);
        return videoMetricRepository.findByVideo_Id(videoId);
    }
}
