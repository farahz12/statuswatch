package com.example.statuswatch;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MonitorService {

    private final MonitorRepository repository;
    private final AllowedHosts allowedHosts;

    public MonitorService(MonitorRepository repository, AllowedHosts allowedHosts) {
        this.repository = repository;
        this.allowedHosts = allowedHosts;
    }

    public List<Monitor> findAll() {
        return repository.findAll();
    }

    public Monitor create(MonitorRequest request) {
        if (!allowedHosts.accepts(request.url())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Adresse non autorisée");
        }
        if (repository.existsByUrl(request.url())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Adresse déjà surveillée");
        }
        return repository.save(new Monitor(request.name(), request.url()));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Site inconnu");
        }
        repository.deleteById(id);
    }
}