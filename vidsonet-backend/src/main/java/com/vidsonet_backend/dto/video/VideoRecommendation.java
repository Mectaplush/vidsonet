package com.vidsonet_backend.dto.video;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VideoRecommendation {
    private Long id;
    private String title;
    private String description;
    private String videoUrl;
    private String thumbnailUrl;
    private int duration;
    private String channelName;
    private float relevanceScore;
}