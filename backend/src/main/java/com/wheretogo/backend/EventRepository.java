package com.wheretogo.backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    // Método bônus: O Spring Boot cria a query SQL automaticamente só pelo nome do método!
    List<Event> findByUserId(Long userId);
}