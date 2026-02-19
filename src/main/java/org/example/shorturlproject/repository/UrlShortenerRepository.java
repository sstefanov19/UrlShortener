package org.example.shorturlproject.repository;

import org.example.shorturlproject.dto.LongUrlProjection;
import org.example.shorturlproject.dto.UrlShortenerResponse;
import org.example.shorturlproject.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlShortenerRepository extends JpaRepository<Url , Long> {

    Boolean existsByShortCode(String short_url);
    Optional<LongUrlProjection> findByShortCode(String shortCode);
}
