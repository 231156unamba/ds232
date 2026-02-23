package com.example.__2ds2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.__2ds2.model.Articulo;
import com.example.__2ds2.service.ArticuloService;

import java.util.List;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {
    
    @Autowired
    private ArticuloService articuloService;
    
    @GetMapping
    public ResponseEntity<List<Articulo>> obtenerTodos() {
        List<Articulo> articulos = articuloService.listarTodos();
        return ResponseEntity.ok(articulos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        return articuloService.buscarPorId(id)
            .map(ResponseEntity::ok)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, 
                "Artículo no encontrado con id: " + id
            ));
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Articulo> crearArticulo(@RequestBody Articulo articulo) {
        try {
            Articulo nuevoArticulo = articuloService.guardar(articulo);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoArticulo);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizarArticulo(
            @PathVariable Long id, 
            @RequestBody Articulo articulo) {
        try {
            Articulo articuloActualizado = articuloService.actualizar(id, articulo);
            return ResponseEntity.ok(articuloActualizado);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarArticulo(@PathVariable Long id) {
        try {
            articuloService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
