package com.example.videoapp.controller;

import com.example.videoapp.dto.CreateVideoRequest;
import com.example.videoapp.dto.MonetizationReviewRequest;
import com.example.videoapp.dto.ProcessFailRequest;
import com.example.videoapp.dto.UploadVideoRequest;
import com.example.videoapp.dto.VideoResponse;
import com.example.videoapp.entity.VideoStatus;
import com.example.videoapp.mapper.VideoMapper;
import com.example.videoapp.service.VideoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService videoService;
    private final VideoMapper videoMapper;

    public VideoController(VideoService videoService, VideoMapper videoMapper) {
        this.videoService = videoService;
        this.videoMapper = videoMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VideoResponse create(@Valid @RequestBody CreateVideoRequest request) {
        return videoMapper.toResponse(videoService.create(request));
    }

    @GetMapping
    public List<VideoResponse> getVideos(@RequestParam(required = false) Long authorId,
                                         @RequestParam(required = false) VideoStatus status) {
        return videoService.getVideos(authorId, status).stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public VideoResponse getById(@PathVariable Long id) {
        return videoMapper.toResponse(videoService.getById(id));
    }

    @PostMapping("/{id}/upload")
    public VideoResponse upload(@PathVariable Long id, @Valid @RequestBody UploadVideoRequest request) {
        return videoMapper.toResponse(videoService.upload(id, request));
    }

    @PostMapping("/{id}/process")
    public VideoResponse startProcessing(@PathVariable Long id) {
        return videoMapper.toResponse(videoService.startProcessing(id));
    }

    @PostMapping("/{id}/process-success")
    public VideoResponse completeSuccess(@PathVariable Long id) {
        return videoMapper.toResponse(videoService.completeProcessingSuccess(id));
    }

    @PostMapping("/{id}/process-fail")
    public VideoResponse completeFail(@PathVariable Long id, @Valid @RequestBody ProcessFailRequest request) {
        return videoMapper.toResponse(videoService.completeProcessingFail(id, request));
    }

    @PostMapping("/{id}/monetization-review")
    public VideoResponse reviewMonetization(@PathVariable Long id,
                                            @Valid @RequestBody MonetizationReviewRequest request) {
        return videoMapper.toResponse(videoService.reviewMonetization(id, request));
    }

    @PostMapping("/{id}/publish")
    public VideoResponse publish(@PathVariable Long id) {
        return videoMapper.toResponse(videoService.publish(id));
    }
}
