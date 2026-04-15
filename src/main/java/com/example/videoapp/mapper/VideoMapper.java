package com.example.videoapp.mapper;

import com.example.videoapp.dto.VideoResponse;
import com.example.videoapp.entity.MonetizationStatus;
import com.example.videoapp.entity.Video;
import com.example.videoapp.entity.VideoStatus;
import org.springframework.stereotype.Component;

@Component
public class VideoMapper {

    public VideoResponse toResponse(Video video) {
        VideoResponse response = new VideoResponse();
        response.setId(video.getId());
        response.setAuthorId(video.getAuthor().getId());
        response.setTitle(video.getTitle());
        response.setDescription(video.getDescription());
        response.setFileName(video.getFileName());
        response.setVisibility(video.getVisibility());
        response.setMonetizationRequested(video.isMonetizationRequested());
        response.setStatus(video.getStatus());
        response.setMonetizationStatus(video.getMonetizationStatus());
        response.setRejectionReason(video.getRejectionReason());
        response.setCreatedAt(video.getCreatedAt());
        response.setUpdatedAt(video.getUpdatedAt());
        response.setPublishedAt(video.getPublishedAt());
        response.setMonetized(video.getStatus() == VideoStatus.PUBLISHED
                && video.getMonetizationStatus() == MonetizationStatus.ALLOWED);
        return response;
    }
}
