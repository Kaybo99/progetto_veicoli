package com.betacom.jpa.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.betacom.jpa.dto.input.BiciReq;
import com.betacom.jpa.dto.output.BiciDTO;
import com.betacom.jpa.services.interfaces.IBiciService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/bici")
@RequiredArgsConstructor
@Slf4j
public class BiciController {

    private final IBiciService service;


  
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody BiciReq req) throws Exception {

        log.debug("create bici {}", req);

        service.create(req);

        return ResponseEntity.ok().build();
    }


 
    @GetMapping
    public ResponseEntity<List<BiciDTO>> getAll() {

        log.debug("getAll bici");

        return ResponseEntity.ok(service.getAll());
    }


    
    @GetMapping("/{id}")
    public ResponseEntity<BiciDTO> getById(@PathVariable Integer id) {

        log.debug("getById bici {}", id);

        return ResponseEntity.ok(service.getById(id));
    }


  
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @RequestBody BiciReq req) throws Exception {

        log.debug("update bici {} {}", id, req);

        service.update(id, req);

        return ResponseEntity.ok().build();
    }


    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        log.debug("delete bici {}", id);

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}