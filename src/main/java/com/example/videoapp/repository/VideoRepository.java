package com.example.videoapp.repository;

import com.example.videoapp.entity.Video;
import com.example.videoapp.entity.VideoStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {

    List<Video> findByAuthor_Id(Long authorId);

    List<Video> findByStatus(VideoStatus status);

    List<Video> findByAuthor_IdAndStatus(Long authorId, VideoStatus status);
}
