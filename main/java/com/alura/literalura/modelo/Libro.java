package com.alura.literalura.modelo;
import jakarta.persistence .*;


    @Entity  // ← Esto hace que sea una entidad JPA
    @Table(name = "libros")  // ← Nombre de la tabla en la base de datos
    public class Libro {

        @Id  // ← Indica que este campo es la clave primaria
        @GeneratedValue(strategy = GenerationType.IDENTITY)  // ← Autoincremental
        private Long id;

        @Column(unique = true, nullable = false)  // ← Restricciones en la base de datos
        private String titulo;

        private String autor;

        private String idioma;

        private Integer descargas;

        // Constructor vacío (obligatorio para JPA)
        public Libro() {
        }

        // Getters y setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getAutor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public String getIdioma() {
            return idioma;
        }

        public void setIdioma(String idioma) {
            this.idioma = idioma;
        }

        public Integer getDescargas() {
            return descargas;
        }

        public void setDescargas(Integer descargas) {
            this.descargas = descargas;
        }

        @Override
        public String toString() {
            return "Libro{" +
                    "id=" + id +
                    ", título='" + titulo + '\'' +
                    ", autor='" + autor + '\'' +
                    ", idioma='" + idioma + '\'' +
                    ", descargas=" + descargas +
                    '}';
        }
    }
