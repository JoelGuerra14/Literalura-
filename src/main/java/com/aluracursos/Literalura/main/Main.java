package com.aluracursos.Literalura.main;

import com.aluracursos.Literalura.model.*;
import com.aluracursos.Literalura.repository.AutorRepository;
import com.aluracursos.Literalura.repository.LibroRepository;
import com.aluracursos.Literalura.service.ConsumoAPI;
import com.aluracursos.Literalura.service.ConvierteDatos;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Main(LibroRepository libroRepository, AutorRepository autorRepository){
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }
    public void muestraMenu(){
        var opcion = -1;
        while (opcion != 0){
            var menu = """
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    """;
            System.out.println(menu);

            try {
                var tec = teclado.nextLine();
                opcion = Integer.parseInt(tec);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    listarAutores();
                    break;
                case 4:
                    listarAutoresVivos();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;

                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private DatosLibro getDatosLibro(){
        System.out.println("Ingrese el titulo del Libro que desea buscar");
        String titulo = teclado.nextLine();

        var json = consumoAPI.obtenerDatos("https://gutendex.com/books/?search=" + titulo.replace(" ", "+"));
        var datos = conversor.obtenerDatos(json, Datos.class);

        return datos.libros().stream()
                .filter(l -> l.titulo().toLowerCase().contains(titulo.toLowerCase()))
                .findFirst()
                .orElse(null);
    }

    private void buscarLibroPorTitulo() {
        DatosLibro datosLibro = getDatosLibro();

        if (datosLibro != null) {
            Libro libro  = new Libro(datosLibro);
            System.out.println(libro);
            Optional<Libro> libroExistente = libroRepository.findByTitulo(libro.getTitulo());
            if (libroExistente.isPresent()){
                System.out.println("Ya existe ese libro");
            } else {
                libroRepository.save(libro);
            }
        } else {
            System.out.println("Libro no encontrado");
        }

    }

    private void listarLibros() {
        System.out.println(libroRepository.findAll());
    }

    private void listarAutores() {
        System.out.println(autorRepository.findAll());
    }

    private void listarAutoresVivos() {
        System.out.println("Ingrese la fecha para buscar");
        var fecha = teclado.nextInt();
        teclado.nextLine();
        var autores = autorRepository.listarAutoresVivosEnFecha(fecha);
        System.out.println(autores.isEmpty() ? "Autores no encontrados" : autores);
    }

    private void listarLibrosPorIdioma(){
        System.out.println("Ingrese el idioma a buscar");
        System.out.println("es - español");
        System.out.println("en - ingles");
        System.out.println("fr - frances");
        System.out.println("pt - portugues");

        Idioma idioma = Idioma.valueOf(teclado.nextLine().toUpperCase());
        var libros = libroRepository.findByIdioma(idioma);
        System.out.println(libros.isEmpty() ? "Libros no encontrados" : libros);
    }
}