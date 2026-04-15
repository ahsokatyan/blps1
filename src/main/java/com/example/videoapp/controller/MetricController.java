package com.example.videoapp.controller;

import com.example.videoapp.dto.CreateVideoMetricRequest;
import com.example.videoapp.dto.VideoMetricResponse;
import com.example.videoapp.mapper.VideoMetricMapper;
import com.example.videoapp.service.RevenueService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/videos/{id}/metrics")
public class MetricController {

    private final RevenueService revenueService;
    private final VideoMetricMapper videoMetricMapper;

    public MetricController(RevenueService revenueService, VideoMetricMapper videoMetricMapper) {
        this.revenueService = revenueService;
        this.videoMetricMapper = videoMetricMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VideoMetricResponse addMetric(@PathVariable("id") Long videoId,
                                         @Valid @RequestBody CreateVideoMetricRequest request) {
        return videoMetricMapper.toResponse(revenueService.addMetric(videoId, request));
    }

    @GetMapping
    public List<VideoMetricResponse> getMetrics(@PathVariable("id") Long videoId) {
        return revenueService.getMetrics(videoId).stream()
                .map(videoMetricMapper::toResponse)
                .toList();
    }
}
