package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.models.Libro;

import com.aluracursos.literalura.repository.AutorRepository;
import com.aluracursos.literalura.repository.LibroRepository;
import com.aluracursos.literalura.service.CatalogoService;
import com.aluracursos.literalura.service.ConsumoAPI;
import com.aluracursos.literalura.service.ConvierteDatos;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class PrincipalLiteralura {


    private final CatalogoService catalogoService;
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi;
    private ConvierteDatos conversor;

    private final String URL_BASE = "https://gutendex.com/books/?search=";

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    private List<Libro> libros;
    private Optional<Libro> libroBuscado;

    public PrincipalLiteralura(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @Component
    public void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("""
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un año determinado
                    5 - Listar libros por idioma
                    0 - Salir
                    """);

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                //case 2 -> listarTodosLosLibros();
                //case 3 -> listarTodosLosAutores();
                //case 4 -> listarAutoresVivos();
                //case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }






        }
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Ingrese el nombre del libro que desea buscar.");
        String nombre = teclado.nextLine();
        catalogoService.buscarPorTitulo(nombre);

    }


}



