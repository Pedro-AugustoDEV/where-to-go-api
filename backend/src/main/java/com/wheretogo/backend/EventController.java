package com.wheretogo.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "*") // Permite requisições do seu app React Native
public class EventController {

    @Autowired
    private EventRepository repository;

    // Retorna todos os eventos
    @GetMapping
    public List<Event> getAllEvents() {
        return repository.findAll();
    }

    // Salva o evento e suas múltiplas fotos
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        // Vincula o evento a cada foto antes de salvar no banco
        if (event.getPhotos() != null) {
            event.getPhotos().forEach(photo -> photo.setEvent(event));
        }
        return repository.save(event);
    }

    // --- NOVO: MÉTODO PARA DELETAR O EVENTO ---
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        repository.deleteById(id);
    }
}