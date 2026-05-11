package battleship;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Board player1Board = new Board();
        Board player2Board = new Board();
        int read;

        try (Scanner scanner = new Scanner(System.in)) {
            Field startField;
            Field endField;
            Ship newShip;
            String shotPosition;

            System.out.println("Player 1, place your ships on the game field");

            do {
                System.out.println("Enter the coordinates of the Aircraft Carrier (5 cells):");
                startField = player1Board.getPlayerField(scanner.next());
                endField = player1Board.getPlayerField(scanner.next());
                newShip = new Ship("Aircraft Carrier", 5);
            } while (!player1Board.addShip(startField, endField, newShip));
            player1Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Battleship (4 cells):");
                startField = player1Board.getPlayerField(scanner.next());
                endField = player1Board.getPlayerField(scanner.next());
                newShip = new Ship("Battleship", 4);
            } while (!player1Board.addShip(startField, endField, newShip));
            player1Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Submarine (3 cells):");
                startField = player1Board.getPlayerField(scanner.next());
                endField = player1Board.getPlayerField(scanner.next());
                newShip = new Ship("Submarine", 3);
            } while (!player1Board.addShip(startField, endField, newShip));
            player1Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Cruiser (3 cells):");
                startField = player1Board.getPlayerField(scanner.next());
                endField = player1Board.getPlayerField(scanner.next());
                newShip = new Ship("Cruiser", 3);
            } while (!player1Board.addShip(startField, endField, newShip));
            player1Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Destroyer (2 cells):");
                startField = player1Board.getPlayerField(scanner.next());
                endField = player1Board.getPlayerField(scanner.next());
                newShip = new Ship("Destroyer", 2);
            } while (!player1Board.addShip(startField, endField, newShip));
            player1Board.printBoard();

            System.out.println("Press Enter and pass the move to another player");
            read = System.in.read(new byte[2]);

            do {
                System.out.println("Enter the coordinates of the Aircraft Carrier (5 cells):");
                startField = player2Board.getPlayerField(scanner.next());
                endField = player2Board.getPlayerField(scanner.next());
                newShip = new Ship("Aircraft Carrier", 5);
            } while (!player2Board.addShip(startField, endField, newShip));
            player2Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Battleship (4 cells):");
                startField = player2Board.getPlayerField(scanner.next());
                endField = player2Board.getPlayerField(scanner.next());
                newShip = new Ship("Battleship", 4);
            } while (!player2Board.addShip(startField, endField, newShip));
            player2Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Submarine (3 cells):");
                startField = player2Board.getPlayerField(scanner.next());
                endField = player2Board.getPlayerField(scanner.next());
                newShip = new Ship("Submarine", 3);
            } while (!player2Board.addShip(startField, endField, newShip));
            player2Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Cruiser (3 cells):");
                startField = player2Board.getPlayerField(scanner.next());
                endField = player2Board.getPlayerField(scanner.next());
                newShip = new Ship("Cruiser", 3);
            } while (!player2Board.addShip(startField, endField, newShip));
            player2Board.printBoard();

            do {
                System.out.println("Enter the coordinates of the Destroyer (2 cells):");
                startField = player2Board.getPlayerField(scanner.next());
                endField = player2Board.getPlayerField(scanner.next());
                newShip = new Ship("Destroyer", 2);
            } while (!player2Board.addShip(startField, endField, newShip));
            player2Board.printBoard();

            do {
                System.out.println("Press Enter and pass the move to another player");
                read = System.in.read(new byte[2]);
                System.out.println("...");

                do {
                    player2Board.printEnemyBoard();
                    System.out.println("---------------------");
                    player1Board.printBoard();
                    System.out.println("Player 1, it's your turn:");
                    shotPosition = scanner.next();
                } while (!player2Board.move(shotPosition));

                System.out.println("Press Enter and pass the move to another player");
                read = System.in.read(new byte[2]);
                System.out.println("...");

                do {
                    player1Board.printEnemyBoard();
                    System.out.println("---------------------");
                    player2Board.printBoard();
                    System.out.println("Player 2, it's your turn:");
                    shotPosition = scanner.next();
                } while (!player1Board.move(shotPosition));

            } while (player1Board.isAnyShipLeft() && player2Board.isAnyShipLeft());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
