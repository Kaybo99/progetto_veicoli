package com.betacom.jpa.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.betacom.jpa.dto.input.MotoReq;
import com.betacom.jpa.dto.output.MotoDTO;
import com.betacom.jpa.services.interfaces.IMotoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/moto")
@RequiredArgsConstructor
@Slf4j
public class MotoController {

    private final IMotoService service;


   
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody MotoReq req) throws Exception {

        log.debug("create moto {}", req);

        service.create(req);

        return ResponseEntity.ok().build();
    }


 
    @GetMapping
    public ResponseEntity<List<MotoDTO>> getAll() {

        log.debug("getAll moto");

        return ResponseEntity.ok(service.getAll());
    }


   
    @GetMapping("/{id}")
    public ResponseEntity<MotoDTO> getById(@PathVariable Integer id) {

        log.debug("getById moto {}", id);

        return ResponseEntity.ok(service.getById(id));
    }


    
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @RequestBody MotoReq req) throws Exception {

        log.debug("update moto {} {}", id, req);

        service.update(id, req);

        return ResponseEntity.ok().build();
    }


  
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        log.debug("delete moto {}", id);

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}