package com.example.videoapp.service;

import com.example.videoapp.dto.CreateVideoRequest;
import com.example.videoapp.dto.MonetizationReviewRequest;
import com.example.videoapp.dto.ProcessFailRequest;
import com.example.videoapp.dto.UploadVideoRequest;
import com.example.videoapp.entity.MonetizationStatus;
import com.example.videoapp.entity.User;
import com.example.videoapp.entity.Video;
import com.example.videoapp.entity.VideoStatus;
import com.example.videoapp.exception.BadRequestException;
import com.example.videoapp.exception.NotFoundException;
import com.example.videoapp.repository.VideoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VideoService {

    private final VideoRepository videoRepository;
    private final UserService userService;
    private final MonetizationService monetizationService;

    public VideoService(VideoRepository videoRepository,
                        UserService userService,
                        MonetizationService monetizationService) {
        this.videoRepository = videoRepository;
        this.userService = userService;
        this.monetizationService = monetizationService;
    }

    @Transactional
    public Video create(CreateVideoRequest request) {
        User author = userService.getById(request.getAuthorId());

        Video video = new Video();
        video.setAuthor(author);
        video.setTitle(request.getTitle());
        video.setDescription(request.getDescription());
        video.setVisibility(request.getVisibility());
        video.setMonetizationRequested(Boolean.TRUE.equals(request.getMonetizationRequested()));
        video.setStatus(VideoStatus.DRAFT);
        video.setMonetizationStatus(MonetizationStatus.NOT_REQUESTED);
        return videoRepository.save(video);
    }

    @Transactional(readOnly = true)
    public List<Video> getVideos(Long authorId, VideoStatus status) {
        if (authorId != null && status != null) {
            return videoRepository.findByAuthor_IdAndStatus(authorId, status);
        }
        if (authorId != null) {
            return videoRepository.findByAuthor_Id(authorId);
        }
        if (status != null) {
            return videoRepository.findByStatus(status);
        }
        return videoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Video getById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Video with id " + id + " not found"));
    }

    @Transactional
    public Video upload(Long id, UploadVideoRequest request) {
        Video video = getById(id);
        if (video.getStatus() != VideoStatus.DRAFT) {
            throw new BadRequestException("Video file can be uploaded only for DRAFT videos");
        }
        video.setFileName(request.getFileName());
        video.setStatus(VideoStatus.UPLOADED);
        video.setRejectionReason(null);
        return video;
    }

    @Transactional
    public Video startProcessing(Long id) {
        Video video = getById(id);
        if (video.getStatus() != VideoStatus.UPLOADED) {
            throw new BadRequestException("Only UPLOADED videos can be moved to PROCESSING");
        }
        video.setStatus(VideoStatus.PROCESSING);
        return video;
    }

    @Transactional
    public Video completeProcessingSuccess(Long id) {
        Video video = getById(id);
        monetizationService.markProcessingSuccess(video);
        return video;
    }

    @Transactional
    public Video completeProcessingFail(Long id, ProcessFailRequest request) {
        Video video = getById(id);
        if (video.getStatus() != VideoStatus.PROCESSING) {
            throw new BadRequestException("Only videos in PROCESSING status can fail processing");
        }
        video.setStatus(VideoStatus.REJECTED);
        video.setRejectionReason(request.getReason());
        video.setMonetizationStatus(video.isMonetizationRequested()
                ? MonetizationStatus.DENIED
                : MonetizationStatus.NOT_REQUESTED);
        return video;
    }

    @Transactional
    public Video reviewMonetization(Long id, MonetizationReviewRequest request) {
        Video video = getById(id);
        monetizationService.review(video, Boolean.TRUE.equals(request.getAllowed()));
        return video;
    }

    @Transactional
    public Video publish(Long id) {
        Video video = getById(id);
        if (video.getStatus() != VideoStatus.READY_FOR_REVIEW) {
            throw new BadRequestException("Only READY_FOR_REVIEW videos can be published");
        }
        if (video.isMonetizationRequested()
                && video.getMonetizationStatus() != MonetizationStatus.ALLOWED
                && video.getMonetizationStatus() != MonetizationStatus.DENIED) {
            throw new BadRequestException("Monetization review must be completed before publication");
        }
        if (!video.isMonetizationRequested()) {
            video.setMonetizationStatus(MonetizationStatus.NOT_REQUESTED);
        }
        video.setStatus(VideoStatus.PUBLISHED);
        video.setPublishedAt(LocalDateTime.now());
        return video;
    }
}
