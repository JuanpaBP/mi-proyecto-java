package com.steamdb;

import com.steamdb.model.Game;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Steam Games Database ---");

        Game game1 = new Game(1L, "Counter-Strike 2", "FPS", 250.5);
        Game game2 = new Game(2L, "The Witcher 3: Wild Hunt", "RPG", 120.0);

        System.out.println("Cargando juegos de prueba:");
        System.out.println(game1);
        System.out.println(game2);
    }
}
