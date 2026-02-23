package com.example.__2ds2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.__2ds2.model.Articulo;
import com.example.__2ds2.repository.ArticuloRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ArticuloService {
    
    @Autowired
    private ArticuloRepository articuloRepository;
    
    public List<Articulo> listarTodos() {
        return articuloRepository.findAll();
    }
    
    public Optional<Articulo> buscarPorId(Long id) {
        return articuloRepository.findById(id);
    }
    
    public Articulo guardar(Articulo articulo) {
        if (articulo.getNombre() == null || articulo.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artículo es obligatorio.");
        }
        
        if (articulo.getPrecio() != null && articulo.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        
        return articuloRepository.save(articulo);
    }
    
    public Articulo actualizar(Long id, Articulo articuloActualizado) {
        return articuloRepository.findById(id)
            .map(articulo -> {
                if (articuloActualizado.getNombre() != null) {
                    articulo.setNombre(articuloActualizado.getNombre());
                }
                if (articuloActualizado.getDescripcion() != null) {
                    articulo.setDescripcion(articuloActualizado.getDescripcion());
                }
                if (articuloActualizado.getPrecio() != null) {
                    if (articuloActualizado.getPrecio() < 0) {
                        throw new IllegalArgumentException("El precio no puede ser negativo.");
                    }
                    articulo.setPrecio(articuloActualizado.getPrecio());
                }
                return articuloRepository.save(articulo);
            })
            .orElseThrow(() -> new IllegalArgumentException("Artículo no encontrado con id: " + id));
    }
    
    public void eliminar(Long id) {
        if (!articuloRepository.existsById(id)) {
            throw new IllegalArgumentException("Artículo no encontrado con id: " + id);
        }
        articuloRepository.deleteById(id);
    }
}
