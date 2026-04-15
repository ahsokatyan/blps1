package com.example.videoapp.service;

import com.example.videoapp.entity.MonetizationStatus;
import com.example.videoapp.entity.Video;
import com.example.videoapp.entity.VideoStatus;
import com.example.videoapp.exception.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class MonetizationService {

    public void markProcessingSuccess(Video video) {
        if (video.getStatus() != VideoStatus.PROCESSING) {
            throw new BadRequestException("Only videos in PROCESSING status can complete processing");
        }
        video.setStatus(VideoStatus.READY_FOR_REVIEW);
        video.setRejectionReason(null);
        video.setMonetizationStatus(video.isMonetizationRequested()
                ? MonetizationStatus.PENDING_REVIEW
                : MonetizationStatus.NOT_REQUESTED);
    }

    public void review(Video video, boolean allowed) {
        if (!video.isMonetizationRequested()) {
            throw new BadRequestException("Monetization was not requested for this video");
        }
        if (video.getStatus() != VideoStatus.READY_FOR_REVIEW) {
            throw new BadRequestException("Monetization review is available only for READY_FOR_REVIEW videos");
        }
        if (video.getMonetizationStatus() != MonetizationStatus.PENDING_REVIEW) {
            throw new BadRequestException("Monetization review is already completed");
        }
        video.setMonetizationStatus(allowed ? MonetizationStatus.ALLOWED : MonetizationStatus.DENIED);
    }
}
