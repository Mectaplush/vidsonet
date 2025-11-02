package com.vidsonet_backend.service.ai;

import com.vidsonet_backend.model.Video;
import com.vidsonet_backend.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VideoIndexingService {

    private final VideoRepository videoRepository;
    private final EmbeddingService embeddingService;
    private static final int BATCH_SIZE = 10;

    @EventListener(ApplicationReadyEvent.class)
    public void indexExistingVideos() {
        log.info("Starting to index existing videos...");
        
        // Run in background to avoid blocking application startup
        new Thread(this::performIndexing).start();
    }

    private void performIndexing() {
        try {
            int page = 0;
            int totalIndexed = 0;
            
            while (true) {
                Page<Video> videoPage = videoRepository.findAll(PageRequest.of(page, BATCH_SIZE));
                List<Video> videos = videoPage.getContent();
                
                if (videos.isEmpty()) {
                    break;
                }
                
                log.info("Indexing batch {} with {} videos", page + 1, videos.size());
                
                // Process videos in batch
                Flux.fromIterable(videos)
                    .flatMap(video -> 
                        embeddingService.upsertVideoEmbedding(
                            video.getId(), 
                            video.getTitle(), 
                            video.getDescription()
                        ).onErrorResume(error -> {
                            log.error("Failed to index video {}: {}", video.getId(), error.getMessage());
                            return Mono.empty();
                        })
                    )
                    .then()
                    .block(Duration.ofMinutes(5)); // Wait for batch to complete
                
                totalIndexed += videos.size();
                page++;
                
                // Small delay between batches to avoid overwhelming the API
                Thread.sleep(1000);
            }
            
            log.info("Completed indexing {} videos", totalIndexed);
            
        } catch (Exception e) {
            log.error("Error during video indexing: ", e);
        }
    }

    public void reindexAllVideos() {
        log.info("Manual reindexing of all videos requested");
        new Thread(this::performIndexing).start();
    }
}
