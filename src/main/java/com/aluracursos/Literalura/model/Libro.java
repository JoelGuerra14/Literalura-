package com.aluracursos.Literalura.model;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String titulo;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "autor_id")
    private Autor autor;
    @Enumerated(EnumType.STRING)
    private Idioma idioma;
    private Double numeroDescargas;

    public Libro(){}
    public Libro(DatosLibro datosLibro) {
        this.titulo = datosLibro.titulo();
        if (datosLibro.autor() != null && !datosLibro.autor().isEmpty()) {
            DatosAutor autorDatos = datosLibro.autor().get(0);
            this.autor = new Autor(
                    autorDatos.nombre(),
                    autorDatos.fechaNacimiento(),
                    autorDatos.fechaFallecimiento()
            );
        } else {
            this.autor = null;
        }
        this.idioma = Idioma.fromString(datosLibro.idioma().getFirst());
        this.numeroDescargas = datosLibro.numeroDescargas();
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public Double getNumeroDescargas() {
        return numeroDescargas;
    }

    public void setNumeroDescargas(Double numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    @Override
    public String toString() {
        return
                "-------------LIBRO------------\n" +
                "Titulo = " + titulo + '\n' +
                "Autor = "+ autor + '\n' +
                "Idioma = " + idioma + '\n' +
                "NumeroDescargas = " + numeroDescargas +'\n' +
                "--------------------------------\n\n";

    }
}
