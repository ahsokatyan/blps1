package com.example.videoapp.dto;

import com.example.videoapp.entity.MonetizationStatus;
import com.example.videoapp.entity.VideoStatus;
import com.example.videoapp.entity.Visibility;
import java.time.LocalDateTime;

public class VideoResponse {

    private Long id;
    private Long authorId;
    private String title;
    private String description;
    private String fileName;
    private Visibility visibility;
    private boolean monetizationRequested;
    private VideoStatus status;
    private MonetizationStatus monetizationStatus;
    private String rejectionReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime publishedAt;
    private boolean monetized;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Visibility getVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    public boolean isMonetizationRequested() {
        return monetizationRequested;
    }

    public void setMonetizationRequested(boolean monetizationRequested) {
        this.monetizationRequested = monetizationRequested;
    }

    public VideoStatus getStatus() {
        return status;
    }

    public void setStatus(VideoStatus status) {
        this.status = status;
    }

    public MonetizationStatus getMonetizationStatus() {
        return monetizationStatus;
    }

    public void setMonetizationStatus(MonetizationStatus monetizationStatus) {
        this.monetizationStatus = monetizationStatus;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }

    public boolean isMonetized() {
        return monetized;
    }

    public void setMonetized(boolean monetized) {
        this.monetized = monetized;
    }
}
