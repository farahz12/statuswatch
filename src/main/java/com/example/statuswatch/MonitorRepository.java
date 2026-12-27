package com.example.statuswatch;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    boolean existsByUrl(String url);
}