package org.example.shorturlproject.model;

import jakarta.persistence.*;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "urls" , indexes = {
        @Index(name= "idx_shortcode" , columnList = "shortCode")
})
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    private String shortCode;
    @NonNull
    private String longUrl;
    private LocalDateTime createdTime;


    public Url(@NonNull String shortCode, @NonNull String longUrl, LocalDateTime createdTime) {
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.createdTime = createdTime;
    }

    public Url() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NonNull String getShortCode() {
        return shortCode;
    }

    public void setShortCode(@NonNull String shortCode) {
        this.shortCode = shortCode;
    }

    public @NonNull String getLongUrl() {
        return longUrl;
    }

    public void setLongUrl(@NonNull String longUrl) {
        this.longUrl = longUrl;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }
}


//  Seq Scan on urls  (cost=0.00..10.88 rows=1 width=516) (actual time=0.026..0.026 rows=0 loops=1)
//   Filter: ((short_code)::text = 'cQce'::text)
//   Rows Removed by Filter: 3
// Planning Time: 0.161 ms
// Execution Time: 0.047 ms
//(5 rows)