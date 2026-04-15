package com.example.videoapp.dto;

import com.example.videoapp.entity.Visibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateVideoRequest {

    @NotNull
    private Long authorId;

    @NotBlank
    @Size(max = 255)
    private String title;

    private String description;

    @NotNull
    private Visibility visibility;

    @NotNull
    private Boolean monetizationRequested;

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

    public Visibility getVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    public Boolean getMonetizationRequested() {
        return monetizationRequested;
    }

    public void setMonetizationRequested(Boolean monetizationRequested) {
        this.monetizationRequested = monetizationRequested;
    }
}
