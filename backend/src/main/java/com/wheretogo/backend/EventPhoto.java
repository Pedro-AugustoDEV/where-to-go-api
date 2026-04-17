package com.wheretogo.backend; // <--- Deve ser igual à sua pasta

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "event_photos")
public class EventPhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String imageUrl;

    // Relacionamento com o Evento (Muitas fotos para Um evento)
    @ManyToOne
    @JoinColumn(name = "event_id")
    @JsonBackReference // Evita que o JSON entre em loop infinito
    private Event event;

    // Construtor padrão (obrigatório para o Hibernate)
    public EventPhoto() {}

    // Construtor para facilitar a criação
    public EventPhoto(String imageUrl, Event event) {
        this.imageUrl = imageUrl;
        this.event = event;
    }

    // Getters e Setters (Essenciais para o Spring funcionar)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
}