package com.aluracursos.literalura.service;

import com.aluracursos.literalura.dto.DatosLibro;
import com.aluracursos.literalura.dto.DatosRespuesta;
import com.aluracursos.literalura.models.Libro;
import com.aluracursos.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioLibros {

    private final LibroRepository libroRepository;

    public ServicioLibros(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public void guardarLibro(Libro libro) {
        libroRepository.save(libro);
    }

    public Optional<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainsIgnoreCase(titulo);
    }

    public List<Libro> buscarPorIdioma(String idioma) {
        return libroRepository.findByLenguaje(idioma);
    }

    public List<Libro> top5MasDescargados() {
        return libroRepository.findTop5ByOrderByCantidadDeDescargasDesc();
    }

    public List<Libro> todosLosLibros() {
        return libroRepository.findAll();
    }
}
