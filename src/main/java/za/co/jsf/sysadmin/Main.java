package za.co.jsf.sysadmin;


import za.co.jsf.sysadmin.maingame.Game;

public class Main   {

    public static void main(String[] args) {
        System.out.println("Starting the game...");

        // This will block until the Game window is closed
        javafx.application.Application.launch(Game.class, args);

        System.out.println("Game closed.");
    }
}
