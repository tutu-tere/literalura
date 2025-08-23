package com.alura.literalura;

import com.alura.literalura.dto.DatosLibro;
import com.alura.literalura.service.GutendexService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication {
	public static void main(String[] args) {
		var servicio = new GutendexService();
		var lectura = new Scanner(System.in);

		System.out.println("📚 Bienvenido a Literalura");
		System.out.println("Ingrese el nombre del libro que desea buscar:");
		String titulo = lectura.nextLine();

		try {
			DatosLibro libro = servicio.buscarLibroPorTitulo(titulo);
			System.out.println("\n✅ Libro encontrado:");
			System.out.println("Título: " + libro.titulo());
			System.out.println("ID: " + libro.id());
			System.out.println("Autor: " + libro.autores().get(0).nombre());
			System.out.println("Idioma: " + libro.idiomas().get(0));
			System.out.println("Descargas: " + libro.descargas());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		lectura.close();
	}

}
