package com.wheretogo.backend;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Double latitude;
    private Double longitude;
    private LocalDateTime eventDate;

    // --- CAMPO DO ID DA EMPRESA ---
    @Column(name = "user_id")
    private Long userId;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference 
    private List<EventPhoto> photos = new ArrayList<>();

    public Event() {}

    // --- GETTERS E SETTERS EXTREMAMENTE IMPORTANTES ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }

    // SE ISSO FALTAR, O REACT NATIVE RECEBE NULL:
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<EventPhoto> getPhotos() { return photos; }
    public void setPhotos(List<EventPhoto> photos) { this.photos = photos; }
}