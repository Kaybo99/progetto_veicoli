package com.betacom.jpa.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.betacom.jpa.dto.input.AutoReq;
import com.betacom.jpa.dto.output.AutoDTO;
import com.betacom.jpa.services.interfaces.IAutoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auto")
@RequiredArgsConstructor
@Slf4j
public class AutoController {

    private final IAutoService service;


    @PostMapping
    public ResponseEntity<Void> create(@RequestBody AutoReq req) throws Exception {

        log.debug("create auto {}", req);

        service.create(req);

        return ResponseEntity.ok().build();
    }

 
    @GetMapping
    public ResponseEntity<List<AutoDTO>> getAll() {

        log.debug("getAll auto");

        return ResponseEntity.ok(service.getAll());
    }

 
    @GetMapping("/{id}")
    public ResponseEntity<AutoDTO> getById(@PathVariable Integer id) {

        log.debug("getById auto {}", id);

        return ResponseEntity.ok(service.getById(id));
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @RequestBody AutoReq req) throws Exception {

        log.debug("update auto {} {}", id, req);

        service.update(id, req);

        return ResponseEntity.ok().build();
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        log.debug("delete auto {}", id);

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}