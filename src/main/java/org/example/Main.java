package org.example;

import Classes.Capturable;
import Classes.Legendari;
import Classes.PokeApiService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PokeApiService servicio = new PokeApiService();

        System.out.println("--- POKEDEX JAVA ---");
        System.out.println("Introduce el nombre o numero del Pokemon:");
        String busqueda = sc.nextLine();

        System.out.println("Buscando en la PokeAPI...");

        Legendari miPokemon = servicio.buscarPokemon(busqueda);

        if (miPokemon != null) {
           
            Capturable pokemonCapturado = miPokemon;

            pokemonCapturado.getInformation();
            pokemonCapturado.getSpecialHability();

        } else {
            System.out.println("Error: No se encontró el Pokemon o hubo un error de red.");
        }
    }
}