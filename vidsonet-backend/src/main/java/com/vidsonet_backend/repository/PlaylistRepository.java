package com.vidsonet_backend.repository;

import com.vidsonet_backend.enums.PlaylistType;
import com.vidsonet_backend.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    Optional<Playlist> findByUserIdAndType(Long userId, PlaylistType playlistType);

}
